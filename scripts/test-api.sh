#!/usr/bin/env bash
set -Eeuo pipefail

# Pruebas funcionales para Vehicle Management API + MySQL remoto.
# Requisitos: bash, curl, python3.
# Opcional: TEST_EMAIL y TEST_PASSWORD como variables de entorno.

BASE_URL="${BASE_URL:-http://localhost:8000}"
BASE_URL="${BASE_URL%/}"

PASS=0
FAIL=0
SKIP=0
TOKEN=""
PLATE="T$(printf '%05d' "$RANDOM")"
TMP_BODY="$(mktemp)"

cleanup() {
  rm -f "$TMP_BODY"
}
trap cleanup EXIT

green() { printf '\033[0;32m%s\033[0m\n' "$*"; }
red()   { printf '\033[0;31m%s\033[0m\n' "$*"; }
yellow(){ printf '\033[0;33m%s\033[0m\n' "$*"; }
blue()  { printf '\033[0;34m%s\033[0m\n' "$*"; }

for cmd in curl python3; do
  if ! command -v "$cmd" >/dev/null 2>&1; then
    red "Falta dependencia: $cmd"
    exit 1
  fi
done

# Ejecuta una petición. Uso:
# request METODO RUTA TOKEN BODY
# La respuesta queda en RESPONSE y el estado HTTP en STATUS.
request() {
  local method="$1"
  local path="$2"
  local token="${3:-}"
  local body="${4:-}"
  local -a args

  args=(-sS -X "$method" "$BASE_URL$path" -o "$TMP_BODY" -w '%{http_code}')
  if [[ -n "$token" ]]; then
    args+=(-H "Authorization: Bearer $token")
  fi
  if [[ -n "$body" ]]; then
    args+=(-H "Content-Type: application/json" --data "$body")
  fi

  STATUS="$(curl "${args[@]}")"
  RESPONSE="$(cat "$TMP_BODY")"
}

check_status() {
  local label="$1"
  local expected="$2"
  local actual="$3"

  case " $expected " in
    *" $actual "*)
      green "PASS  $label (HTTP $actual)"
      ((PASS+=1))
      ;;
    *)
      red "FAIL  $label (esperado: $expected; recibido: $actual)"
      printf '      Respuesta: %s\n' "${RESPONSE:0:500}"
      ((FAIL+=1))
      ;;
  esac
}

json() {
  # Convierte argumentos clave=valor en un objeto JSON.
  python3 - "$@" <<'PY'
import json, sys
data = {}
for item in sys.argv[1:]:
    key, value = item.split("=", 1)
    if value.startswith("__INT__:"):
        data[key] = int(value[len("__INT__:"):])
    else:
        data[key] = value
print(json.dumps(data))
PY
}

extract_token() {
  python3 -c '
import json,sys
try:
    data=json.load(sys.stdin)
    print(data.get("accessToken",""))
except Exception:
    print("")
'
}

echo
blue "=============================================="
blue " VEHICLE MANAGEMENT API - PRUEBAS FUNCIONALES"
blue "=============================================="
printf 'URL: %s\nPlaca temporal: %s\n\n' "$BASE_URL" "$PLATE"

# 1. Health check
request GET "/health"
check_status "Health check" "200" "$STATUS"

# 2. La ruta de vehículos debe exigir autenticación
request GET "/api/v1/vehiculos"
check_status "GET vehículos sin JWT" "401 403" "$STATUS"

# 3. Credenciales para probar autenticación real
if [[ -z "${TEST_EMAIL:-}" ]]; then
  read -r -p "Correo de un usuario ACTIVE existente en MySQL: " TEST_EMAIL
fi
if [[ -z "${TEST_PASSWORD:-}" ]]; then
  read -r -s -p "Contraseña (no se mostrará): " TEST_PASSWORD
  echo
fi

if [[ -z "$TEST_EMAIL" || -z "$TEST_PASSWORD" ]]; then
  yellow "SKIP  Login y pruebas protegidas: faltan credenciales."
  ((SKIP+=1))
else
  LOGIN_BODY="$(json "email=$TEST_EMAIL" "password=$TEST_PASSWORD")"

  # 4. Login correcto
  request POST "/api/v1/auth/login" "" "$LOGIN_BODY"
  check_status "Login con credenciales válidas" "200" "$STATUS"

  if [[ "$STATUS" == "200" ]]; then
    TOKEN="$(printf '%s' "$RESPONSE" | extract_token)"
  fi

  if [[ -z "$TOKEN" ]]; then
    red "No se obtuvo accessToken. No se ejecutarán las pruebas protegidas."
    yellow "Comprueba que el usuario exista en MySQL, tenga estado ACTIVE y la contraseña sea correcta."
    ((SKIP+=1))
  else
    green "JWT obtenido correctamente."

    # 5. Login incorrecto
    BAD_LOGIN="$(json "email=$TEST_EMAIL" "password=ClaveIncorrecta-987654")"
    request POST "/api/v1/auth/login" "" "$BAD_LOGIN"
    check_status "Login con contraseña incorrecta" "400 401 403" "$STATUS"

    # 6. Listar vehículos
    request GET "/api/v1/vehiculos" "$TOKEN"
    check_status "Listar vehículos" "200" "$STATUS"

    # 7. Crear vehículo
    CREATE_BODY="$(json \
      "placa=$PLATE" \
      "marca=Toyota" \
      "modelo=Corolla" \
      "version=SE" \
      "color=Blanco" \
      "numPuestos=__INT__:5" \
      "numPuertas=__INT__:4" \
      "combustible=GASOLINA" \
      "kilometros=__INT__:15000" \
      "cilindraje=__INT__:1800" \
      "categoria=AUTOMOVIL")"

    request POST "/api/v1/vehiculos" "$TOKEN" "$CREATE_BODY"
    check_status "Crear vehículo" "200 201" "$STATUS"
    CREATE_STATUS="$STATUS"

    # Si no se creó, no tiene sentido ejecutar pruebas que dependen de él.
    if [[ "$CREATE_STATUS" == "200" || "$CREATE_STATUS" == "201" ]]; then
      # 8. Consultar por placa
      request GET "/api/v1/vehiculos/$PLATE" "$TOKEN"
      check_status "Consultar vehículo creado" "200" "$STATUS"

      # 9. Intentar duplicado
      request POST "/api/v1/vehiculos" "$TOKEN" "$CREATE_BODY"
      check_status "Rechazar placa duplicada" "400 409 422" "$STATUS"

      # 10. Actualizar vehículo
      UPDATE_BODY="$(json \
        "marca=Toyota" \
        "modelo=Corolla" \
        "version=SE Hybrid" \
        "color=Gris" \
        "numPuestos=__INT__:5" \
        "numPuertas=__INT__:4" \
        "combustible=HIBRIDO" \
        "kilometros=__INT__:16000" \
        "cilindraje=__INT__:1800" \
        "categoria=AUTOMOVIL")"

      request PUT "/api/v1/vehiculos/$PLATE" "$TOKEN" "$UPDATE_BODY"
      check_status "Actualizar vehículo" "200" "$STATUS"

      # 11. Rechazar cuerpo vacío/inválido
      request POST "/api/v1/vehiculos" "$TOKEN" "{}"
      check_status "Rechazar vehículo con datos vacíos" "400 422" "$STATUS"

      # 12. Eliminar
      request DELETE "/api/v1/vehiculos/$PLATE" "$TOKEN"
      check_status "Eliminar vehículo" "200 204" "$STATUS"

      # 13. Confirmar que ya no existe
      request GET "/api/v1/vehiculos/$PLATE" "$TOKEN"
      check_status "Consultar vehículo eliminado" "404" "$STATUS"
    else
      yellow "SKIP  Pruebas CRUD dependientes: el vehículo no se creó."
      ((SKIP+=8))
    fi
  fi
fi

echo
blue "==================== RESUMEN ===================="
green  "Correctas: $PASS"
(( FAIL > 0 )) && red "Fallidas:  $FAIL" || printf 'Fallidas:  %s\n' "$FAIL"
(( SKIP > 0 )) && yellow "Omitidas:  $SKIP" || printf 'Omitidas:  %s\n' "$SKIP"
blue "================================================="

if (( FAIL > 0 )); then
  exit 1
fi
exit 0
