# Script para validar la configuración de Appium CI/CD en Windows

Write-Host "================================================" -ForegroundColor Cyan
Write-Host "  Validador de Configuración Appium CI/CD" -ForegroundColor Cyan
Write-Host "================================================" -ForegroundColor Cyan
Write-Host ""

$CHECKS_PASSED = 0
$CHECKS_FAILED = 0

function Check-Status {
    param(
        [int]$ExitCode,
        [string]$Message
    )

    if ($ExitCode -eq 0) {
        Write-Host "✅ PASS: $Message" -ForegroundColor Green
        $script:CHECKS_PASSED++
    }
    else {
        Write-Host "❌ FAIL: $Message" -ForegroundColor Red
        $script:CHECKS_FAILED++
    }
}

# 1. Verificar Java
Write-Host "1. Verificando Java..." -ForegroundColor Yellow
try {
    $javaVersion = java -version 2>&1 | Select-Object -First 1
    Write-Host $javaVersion
    Check-Status 0 "Java instalado"
}
catch {
    Check-Status 1 "Java instalado"
}

Write-Host ""
Write-Host "2. Verificando Maven..." -ForegroundColor Yellow
try {
    $mvnVersion = mvn --version | Select-Object -First 1
    Write-Host $mvnVersion
    Check-Status 0 "Maven instalado"
}
catch {
    Check-Status 1 "Maven instalado"
}

Write-Host ""
Write-Host "3. Verificando estructura del proyecto..." -ForegroundColor Yellow
if (Test-Path "pom.xml") {
    Write-Host "✅ pom.xml encontrado" -ForegroundColor Green
}
else {
    Write-Host "❌ pom.xml NO encontrado" -ForegroundColor Red
}

if (Test-Path "testng.xml") {
    Write-Host "✅ testng.xml encontrado" -ForegroundColor Green
}
else {
    Write-Host "❌ testng.xml NO encontrado" -ForegroundColor Red
}

if (Test-Path "src/test/resources/features") {
    Write-Host "✅ carpeta features encontrada" -ForegroundColor Green
}
else {
    Write-Host "❌ carpeta features NO encontrada" -ForegroundColor Red
}

if (Test-Path ".github/workflows") {
    Write-Host "✅ workflows configurados" -ForegroundColor Green
    $workflowCount = (Get-ChildItem ".github/workflows/*.yml" 2>/dev/null | Measure-Object).Count
    Write-Host "   $workflowCount workflow(s) encontrado(s)" -ForegroundColor Cyan
}
else {
    Write-Host "❌ workflows NO configurados" -ForegroundColor Red
}

Write-Host ""
Write-Host "4. Listando archivos de workflow..." -ForegroundColor Yellow
if (Test-Path ".github/workflows") {
    Get-ChildItem ".github/workflows/*.yml" -ErrorAction SilentlyContinue | ForEach-Object {
        Write-Host "  📄 $($_.Name)" -ForegroundColor Cyan
    }
}

Write-Host ""
Write-Host "5. Compilando proyecto (Maven clean compile)..." -ForegroundColor Yellow
try {
    $output = mvn clean compile -q -DskipTests=true 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✅ Compilación exitosa" -ForegroundColor Green
        Check-Status 0 "Compilación Maven"
    }
    else {
        Write-Host "❌ Error en compilación" -ForegroundColor Red
        Write-Host $output | Select-Object -Last 5
        Check-Status 1 "Compilación Maven"
    }
}
catch {
    Write-Host "❌ Error ejecutando Maven" -ForegroundColor Red
    Write-Host $_.Exception.Message
    Check-Status 1 "Compilación Maven"
}

Write-Host ""
Write-Host "6. Verificando Appium (si está instalado)..." -ForegroundColor Yellow
try {
    $appiumVersion = npm list -g appium 2>/dev/null
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✅ Appium instalado globalmente" -ForegroundColor Green
        Check-Status 0 "Appium instalado"
    }
    else {
        Write-Host "⚠️  Appium no está instalado (se instalará en CI/CD)" -ForegroundColor Yellow
    }
}
catch {
    Write-Host "⚠️  Appium no disponible (se instalará en CI/CD)" -ForegroundColor Yellow
}

Write-Host ""
Write-Host "7. Verificando Node.js..." -ForegroundColor Yellow
try {
    $nodeVersion = node --version
    Write-Host "   Version: $nodeVersion" -ForegroundColor Cyan
    Check-Status 0 "Node.js instalado"
}
catch {
    Write-Host "⚠️  Node.js no instalado (requerido para Appium)" -ForegroundColor Yellow
}

Write-Host ""
Write-Host "8. Verificando Git..." -ForegroundColor Yellow
try {
    $gitVersion = git --version
    Write-Host "   $gitVersion" -ForegroundColor Cyan
    Check-Status 0 "Git instalado"
}
catch {
    Check-Status 1 "Git instalado"
}

Write-Host ""
Write-Host "================================================" -ForegroundColor Cyan
Write-Host "  Resumen de Verificación" -ForegroundColor Cyan
Write-Host "================================================" -ForegroundColor Cyan
Write-Host "Verificaciones exitosas: $CHECKS_PASSED" -ForegroundColor Green
Write-Host "Verificaciones fallidas: $CHECKS_FAILED" -ForegroundColor Red
Write-Host ""

if ($CHECKS_FAILED -eq 0) {
    Write-Host "✅ La configuración de CI/CD está lista!" -ForegroundColor Green
    Write-Host ""
    Write-Host "Próximos pasos:" -ForegroundColor Cyan
    Write-Host "1. git add .github/workflows/" -ForegroundColor White
    Write-Host "2. git add GITHUB_ACTIONS_SETUP.md" -ForegroundColor White
    Write-Host "3. git commit -m 'Setup CI/CD con GitHub Actions'" -ForegroundColor White
    Write-Host "4. git push origin main" -ForegroundColor White
    Write-Host ""
    Write-Host "Luego puedes:" -ForegroundColor Cyan
    Write-Host "- Ir a GitHub > Actions para monitorear ejecuciones" -ForegroundColor White
    Write-Host "- Hacer un push o PR para triggear los workflows" -ForegroundColor White
    Write-Host ""
    exit 0
}
else {
    Write-Host "❌ Hay problemas en la configuración" -ForegroundColor Red
    Write-Host ""
    Write-Host "Por favor resuelve los items fallidos antes de hacer push." -ForegroundColor Yellow
    exit 1
}

