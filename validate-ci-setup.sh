#!/bin/bash

# Script para validar la configuración de Appium CI/CD

set -e

echo "================================================"
echo "  Validador de Configuración Appium CI/CD"
echo "================================================"
echo ""

# Colores
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Contadores
CHECKS_PASSED=0
CHECKS_FAILED=0

# Función para reportar
check_status() {
    if [ $1 -eq 0 ]; then
        echo -e "${GREEN}✅ PASS${NC}: $2"
        ((CHECKS_PASSED++))
    else
        echo -e "${RED}❌ FAIL${NC}: $2"
        ((CHECKS_FAILED++))
    fi
}

echo "1. Verificando Java..."
java -version 2>&1 | head -3
JAVA_CHECK=$?
check_status $JAVA_CHECK "Java instalado"

echo ""
echo "2. Verificando Maven..."
mvn --version | head -1
MVN_CHECK=$?
check_status $MVN_CHECK "Maven instalado"

echo ""
echo "3. Verificando estructura del proyecto..."
[ -f "pom.xml" ] && echo -e "${GREEN}✅${NC} pom.xml encontrado" || echo -e "${RED}❌${NC} pom.xml NO encontrado"
[ -f "testng.xml" ] && echo -e "${GREEN}✅${NC} testng.xml encontrado" || echo -e "${RED}❌${NC} testng.xml NO encontrado"
[ -d "src/test/resources/features" ] && echo -e "${GREEN}✅${NC} carpeta features encontrada" || echo -e "${RED}❌${NC} carpeta features NO encontrada"
[ -d ".github/workflows" ] && echo -e "${GREEN}✅${NC} workflows configurados" || echo -e "${RED}❌${NC} workflows NO configurados"

echo ""
echo "4. Verificando dependencias Maven..."
mvn dependency:tree -q 2>/dev/null | head -10
check_status $? "Árbol de dependencias"

echo ""
echo "5. Compilando proyecto..."
mvn clean compile -q
COMPILE_CHECK=$?
check_status $COMPILE_CHECK "Compilación exitosa"

echo ""
echo "6. Validando archivos YAML de workflows..."
if command -v yamllint &> /dev/null; then
    for workflow in .github/workflows/*.yml; do
        yamllint -d relaxed "$workflow" 2>/dev/null && echo -e "${GREEN}✅${NC} $workflow" || echo -e "${RED}❌${NC} $workflow"
    done
else
    echo -e "${YELLOW}⚠️${NC} yamllint no instalado (opcional)"
fi

echo ""
echo "7. Verificando Appium Server (si está instalado)..."
if command -v appium &> /dev/null; then
    appium --version
    check_status $? "Appium instalado"
else
    echo -e "${YELLOW}⚠️${NC} Appium no instalado localmente (se instalará en CI/CD)"
fi

echo ""
echo "8. Verificando Android SDK (si está disponible)..."
if command -v adb &> /dev/null; then
    adb devices
    check_status $? "Android SDK disponible"
else
    echo -e "${YELLOW}⚠️${NC} Android SDK no disponible en esta máquina"
fi

echo ""
echo "================================================"
echo "  Resumen de Verificación"
echo "================================================"
echo -e "Verificaciones exitosas: ${GREEN}${CHECKS_PASSED}${NC}"
echo -e "Verificaciones fallidas: ${RED}${CHECKS_FAILED}${NC}"
echo ""

if [ $CHECKS_FAILED -eq 0 ]; then
    echo -e "${GREEN}✅ La configuración de CI/CD está lista!${NC}"
    echo ""
    echo "Próximos pasos:"
    echo "1. git add .github/workflows/"
    echo "2. git add GITHUB_ACTIONS_SETUP.md"
    echo "3. git commit -m 'Setup CI/CD con GitHub Actions'"
    echo "4. git push origin main"
    echo ""
    echo "Luego puedes:"
    echo "- Ir a GitHub > Actions para monitorear ejecuciones"
    echo "- Hacer un push o PR para triggear los workflows"
    exit 0
else
    echo -e "${RED}❌ Hay problemas en la configuración${NC}"
    echo ""
    echo "Por favor resuelve los items fallidos antes de hacer push."
    exit 1
fi

