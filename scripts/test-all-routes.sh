
#!/usr/bin/env bash

set -uo pipefail

BASE_URL="https://vehicle-management-javalin.onrender.com"
API="/api/v1"
PLACA="T28720"
PASS=0
FAIL=0
SKIP=0
TOKEN=""

GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
RESET='\033[0m'

TMP_DIR=$(mktemp -d)
trap 'rm -rf "$TMP_DIR"' EXIT

BODY="$TMP_DIR/body"
HEADERS="$TMP_DIR/headers"

pass() {
    PASS=$((PASS + 1))
    echo -e "${GREEN}PASS${RESET} $1"
}

fail() {
    FAIL=$((FAIL + 1))
    echo -e "${RED}FAIL${RESET} $1 (HTTP $2)"
    cat "$BODY"
    echo
}

skip() {
    SKIP=$((SKIP + 1))
    echo -e "${YELLOW}SKIP${RESET} $1"
}

request() {
    local method="$1"
    local path="$2"
    local auth="$3"
    local data="${4:-}"

    local args=(
        -sS
        -o "$BODY"
        -D "$HEADERS"
        -w "%{http_code}"
        -X "$method"
        "$BASE_URL$path"
    )

    if [[ "$auth" == "yes" ]]; then
        args+=(-H "Authorization: Bearer $TOKEN")
    fi

    if [[ -n "$data" ]]; then
        args+=(-H "Content-Type: application/json" -d "$data")
    fi

    curl "${args[@]}"
}

check() {
    local description="$1"
    local expected="$2"
    local actual="$3"

    if [[ "$actual" == "$expected" ]]; then
        pass "$description (HTTP $actual)"
    else
        fail "$description: esperado $expected, recibido $actual" "$actual"
    fi
}

echo "=============================================="
echo " VEHICLE MANAGEMENT API - TODAS LAS RUTAS"
echo "=============================================="

# 1. HEALTH
CODE=$(request GET /health no)
check "Health check" 200 "$CODE"

# 2. VEHICLES WITHOUT TOKEN
CODE=$(request GET "$API/vehiculos" no)
check "GET vehículos sin JWT" 401 "$CODE"

# 3. INVALID TOKEN
TOKEN="token-invalido"
CODE=$(request GET "$API/vehiculos" yes)
check "GET vehículos con JWT inválido" 401 "$CODE"
TOKEN=""

# 4. LOGIN
read -r -p "Correo del administrador ACTIVE: " EMAIL
read -r -s -p "Contraseña: " PASSWORD
echo

LOGIN_DATA=$(python3 -c '
import json,sys
print(json.dumps({"email":sys.argv[1],"password":sys.argv[2]}))
' "$EMAIL" "$PASSWORD")

CODE=$(request POST "$API/auth/login" no "$LOGIN_DATA")
check "Login administrador" 200 "$CODE"

if [[ "$CODE" != "200" ]]; then
    echo "No se puede continuar sin autenticación."
    echo "Correctas: $PASS | Fallidas: $FAIL | Omitidas: $SKIP"
    exit 1
fi

TOKEN=$(python3 -c '
import json,sys
try:
 print(json.load(open(sys.argv[1])).get("accessToken",""))
except Exception:
 print("")
' "$BODY")

unset PASSWORD LOGIN_DATA

if [[ -z "$TOKEN" ]]; then
    echo "No se encontró accessToken en la respuesta."
    exit 1
fi

pass "Obtención de accessToken"

# 5. GET ALL
CODE=$(request GET "$API/vehiculos" yes)
check "GET todos los vehículos" 200 "$CODE"

# 6. CREATE
CREATE_DATA=$(cat <<EOF
{
  "placa": "$PLACA",
  "marca": "Toyota",
  "modelo": "Corolla",
  "version": "SE-G",
  "color": "Gris",
  "numPuestos": 5,
  "numPuertas": 4,
  "combustible": "GASOLINA",
  "kilometros": 15000,
  "cilindraje": 1800,
  "categoria": "AUTOMOVIL"
}
EOF
)

CODE=$(request POST "$API/vehiculos" yes "$CREATE_DATA")
check "POST crear vehículo" 201 "$CODE"

# 7. DUPLICATE
CODE=$(request POST "$API/vehiculos" yes "$CREATE_DATA")
check "POST vehículo duplicado" 409 "$CODE"

# 8. GET BY PLATE
CODE=$(request GET "$API/vehiculos/$PLACA" yes)
check "GET vehículo por placa" 200 "$CODE"

# 9. UPDATE
UPDATE_DATA=$(cat <<EOF
{
  "marca": "Toyota",
  "modelo": "Corolla",
  "version": "SE-G Actualizado",
  "color": "Negro",
  "numPuestos": 5,
  "numPuertas": 4,
  "combustible": "GASOLINA",
  "kilometros": 20000,
  "cilindraje": 1800,
  "categoria": "AUTOMOVIL"
}
EOF
)

CODE=$(request PUT "$API/vehiculos/$PLACA" yes "$UPDATE_DATA")
check "PUT actualizar vehículo" 200 "$CODE"

# 10. INVALID CREATE
INVALID_DATA='{"placa":"","marca":"","modelo":"","version":"","color":"","numPuestos":0,"numPuertas":-1,"combustible":"","kilometros":-1,"cilindraje":0,"categoria":""}'

CODE=$(request POST "$API/vehiculos" yes "$INVALID_DATA")
check "POST vehículo con datos inválidos" 400 "$CODE"

# 11. NOT FOUND
CODE=$(request GET "$API/vehiculos/ZZZ9999" yes)
check "GET vehículo inexistente" 404 "$CODE"

# 12. UPDATE NOT FOUND
CODE=$(request PUT "$API/vehiculos/ZZZ9999" yes "$UPDATE_DATA")
check "PUT vehículo inexistente" 404 "$CODE"

# 13. DELETE
CODE=$(request DELETE "$API/vehiculos/$PLACA" yes)
check "DELETE vehículo" 204 "$CODE"

# 14. GET AFTER DELETE
CODE=$(request GET "$API/vehiculos/$PLACA" yes)
check "GET vehículo eliminado" 404 "$CODE"

# 15. DELETE AGAIN
CODE=$(request DELETE "$API/vehiculos/$PLACA" yes)
check "DELETE vehículo inexistente" 404 "$CODE"

echo
echo "=============================================="
echo " RESUMEN DE PRUEBAS"
echo "=============================================="
echo -e "${GREEN}Correctas: $PASS${RESET}"
echo -e "${RED}Fallidas:  $FAIL${RESET}"
echo -e "${YELLOW}Omitidas:  $SKIP${RESET}"
echo "=============================================="

if [[ "$FAIL" -gt 0 ]]; then
    exit 1
fi
