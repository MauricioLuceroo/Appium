# Appium — NewPipe

Automatizacion de **NewPipe** con Appium, Cucumber, TestNG, Java y Page Object Model.

## Stack

Appium · Cucumber · TestNG · Java 17 · Maven · POM

## Estructura

```
src/test/
├── java/com/qaappium/
│   ├── hooks/                 Ciclo de vida del driver
│   ├── runners/               Cucumber + TestNG
│   ├── stepdefinitions/       Steps Gherkin
│   ├── pages/                 Page Objects (POM)
│   │   └── newpipe/
│   └── utils/                 Config, driver, waits
└── resources/
    ├── config.properties      Emulador y app NewPipe
    ├── features/              Escenarios .feature
    └── apps/                  APK (opcional)

```

## NewPipe

| Campo | Valor |
|-------|-------|
| Package | `org.schabi.newpipe` |
| Activity | `org.schabi.newpipe.main.MainActivity` |

1. Instala NewPipe en el emulador (APK en [GitHub Releases](https://github.com/TeamNewPipe/NewPipe/releases) o F-Droid).
2. Ajusta `src/test/resources/config.properties` (`deviceName`, `platformVersion`).
3. Si la activity falla al abrir, verifica con:  
   `adb shell dumpsys window | findstr mCurrentFocus`

## Ejecucion

```powershell
appium
mvn test
```

Reporte: `target/cucumber-reports/cucumber.html`

Casos de prueba : https://app.notion.com/p/NewPipe-3b3b7787b6628090af05ec98b102d702?source=copy_link

