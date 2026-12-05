
#!/bin/bash

set -euo pipefail

OLD_PACKAGE="com.jcaa.usersmanagement"
NEW_PACKAGE="com.rabb.vehicles"

echo "======================================"
echo " MIGRACIÓN DE PAQUETES JAVA"
echo "======================================"

if [ ! -d "src" ]; then
    echo "ERROR: Ejecuta el script desde la raíz del proyecto."
    exit 1
fi

echo "[1/3] Buscando archivos Java..."

FILES=$(grep -rl --include="*.java" "$OLD_PACKAGE" src || true)

if [ -z "$FILES" ]; then
    echo "No se encontraron referencias al paquete anterior."
    exit 0
fi

echo "[2/3] Reemplazando paquetes e imports..."

while IFS= read -r FILE; do
    sed -i "s|$OLD_PACKAGE|$NEW_PACKAGE|g" "$FILE"
    echo "Actualizado: $FILE"
done <<< "$FILES"

echo "[3/3] Verificando referencias restantes..."

if grep -R -n --include="*.java" "$OLD_PACKAGE" src; then
    echo "ATENCIÓN: Todavía existen referencias."
    exit 1
fi

echo "======================================"
echo " MIGRACIÓN COMPLETADA"
echo "======================================"
