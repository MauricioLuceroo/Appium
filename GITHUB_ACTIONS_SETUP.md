# GitHub Actions CI/CD Configuration for Appium Tests

## Overview

Se han configurado tres workflows de GitHub Actions para ejecutar los tests de Appium automáticamente:

| Workflow | Archivo | Trigger | Descripción |
|----------|---------|---------|-------------|
| **Main CI/CD Pipeline** | `.github/workflows/main-ci.yml` | Push, PR, Schedule | Pipeline principal con emulador en macOS |
| **Appium Tests - macOS** | `.github/workflows/appium-tests.yml` | Push, PR | Workflow alternativo con emulador |
| **Appium Tests - Linux** | `.github/workflows/appium-tests-linux.yml` | Push, PR | Workflow con emulador en Linux |

## ✨ Características

### 1. **Main CI/CD Pipeline** (Recomendado)
- ✅ Ejecuta en macOS (mejor soporte para emulador)
- ✅ Inicia emulador Android automáticamente
- ✅ Instala y levanta Appium Server
- ✅ Ejecuta todos los tests con Maven
- ✅ Genera reportes HTML y JSON
- ✅ Publica resultados en GitHub
- ✅ Comenta en PRs con resultados
- ✅ Ejecución programada diaria (8 AM UTC)
- ✅ Opción de ejecución manual (workflow_dispatch)

### 2. **Triggers Automáticos**

El workflow se ejecuta automáticamente cuando:
```yaml
- Push a ramas main o develop
- Pull Request a main o develop
- Diariamente a las 8 AM UTC (cron)
- Manualmente desde GitHub Actions tab
```

## 🚀 Configuración Requerida

### 1. **Crear estructura de directorios**
```bash
mkdir -p .github/workflows
```

### 2. **Verificar que el archivo de configuración exista**
- `testng.xml` ✅ (ya existe)
- `pom.xml` ✅ (ya existe)
- `src/test/resources/features/*.feature` ✅ (ya existen)

### 3. **Commit y Push a GitHub**
```bash
git add .github/workflows/
git commit -m "Setup GitHub Actions CI/CD for Appium tests"
git push origin main
```

## 📊 Monitoreo y Reportes

### En GitHub:
1. Ve a la pestaña **Actions** en tu repositorio
2. Selecciona el workflow que quieres monitorear
3. Haz clic en la ejecución (run) específica
4. Revisa logs detallados en tiempo real

### Reportes Generados:
- **Cucumber Reports**: `target/cucumber-reports/cucumber.html`
- **TestNG Reports**: `target/surefire-reports/index.html`
- **JSON Reports**: `target/cucumber-reports/cucumber.json`

### Descargar Artefactos:
1. En la página del workflow run
2. Scroll hacia abajo a "Artifacts"
3. Descarga "Test Reports - macOS" o el que corresponda

## 🔧 Variables de Entorno

Puedes personalizar el comportamiento editando las variables en el workflow:

```yaml
env:
  APPIUM_HOST: localhost
  APPIUM_PORT: 4723
  APPIUM_LOG_LEVEL: warn
```

## ⏱️ Timeouts

- **Job timeout**: 60 minutos (máximo)
- **Emulator startup**: ~30 segundos
- **Appium startup**: ~10 segundos
- **Test execution**: Depende de tus escenarios

## 🐛 Troubleshooting

### ❌ Fallo: "Could not find a connected Android device"

**Causa**: El emulador no se inició correctamente o Appium no se conectó.

**Solución**:
```yaml
# En main-ci.yml, aumentar el tiempo de espera:
- name: Start Appium Server
  run: |
    # Cambiar el loop de 15 a 30 intentos
    for i in {1..30}; do
      # ... resto del script
    done
```

### ❌ Fallo: "Appium Server no respondió"

**Causa**: Puerto 4723 ya está en uso o Appium no se instaló correctamente.

**Solución**:
```yaml
- name: Check port 4723
  run: |
    lsof -i :4723 || echo "Puerto disponible"
    npm install -g appium --force
```

### ⚠️ Tests muy lentos

**Causa**: Emulador con pocos recursos.

**Solución**: Editar `main-ci.yml` línea con `reactivecircus/android-emulator-runner`:
```yaml
cores: 4        # Aumentar de 2 a 4
ram-size: 4096M # Aumentar de 2048M
```

## 📝 Personalización

### Cambiar rama de trigger
```yaml
on:
  push:
    branches: [ main, develop, staging ]  # Añadir más ramas
```

### Ejecutar solo en horario específico
```yaml
schedule:
  - cron: '0 9-17 * * MON-FRI'  # De lunes a viernes, 9 AM a 5 PM
```

### Notificaciones por Slack
Añade este step al final del workflow:
```yaml
- name: Notify Slack on Failure
  if: failure()
  uses: slackapi/slack-github-action@v1
  with:
    webhook-url: ${{ secrets.SLACK_WEBHOOK }}
    payload: |
      {
        "text": "❌ Appium Tests Failed",
        "details": "${{ job.status }}"
      }
```

## 🔐 Secrets (si es necesario)

Si necesitas credenciales para acceder a recursos:

1. Ve a **Settings > Secrets and variables > Actions**
2. Haz clic en "New repository secret"
3. Añade tus secretos
4. Úsalos en el workflow: `${{ secrets.TU_SECRETO }}`

Ejemplo:
```yaml
- name: Usar secreto
  env:
    API_TOKEN: ${{ secrets.API_TOKEN }}
  run: |
    echo "Token disponible en $API_TOKEN"
```

## 📈 Métricas y Estadísticas

Para obtener estadísticas de tus tests:

```bash
# Descargar todos los reportes
gh run download <RUN_ID> -n "Test Reports - macOS"

# Ver histórico de ejecuciones
gh run list --repo owner/repo --workflow main-ci.yml --limit 10
```

## 🎯 Próximos Pasos Opcionales

1. **Badge de estado**: Añade a tu README.md
```markdown
![CI/CD Status](https://github.com/YOUR_USERNAME/appium/actions/workflows/main-ci.yml/badge.svg)
```

2. **Integración con SonarQube** para análisis de código
3. **Publicar reportes** a GitHub Pages
4. **Notificaciones** a Slack/Teams
5. **Artifacts retention** personalizado

## ✅ Verificación

Para verificar que todo está configurado:

```bash
# Comprobar sintaxis YAML
git ls-files '.github/workflows/*.yml' | xargs -I {} sh -c 'echo "Verificando: {}" && python -c "import yaml; yaml.safe_load(open(\"{}\"))" && echo "✅ OK"'
```

## 📞 Support

Si tienes problemas:
1. Revisa los logs en GitHub Actions
2. Verifica la sintaxis YAML
3. Asegúrate que el emulador tenga suficientes recursos
4. Comprueba que Appium se instale correctamente

---

**Último actualizado**: 2026-08-12
**Configuración creada para**: Java 17, Maven 3.9+, Cucumber 7.18.1

