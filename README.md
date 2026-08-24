# Appium - NewPipe

Automatizacion de pruebas funcionales de **NewPipe** con Appium, Cucumber, TestNG y Java (patron Page Object Model).

## Estado de la aplicacion bajo prueba

> La aplicacion NewPipe puede presentar comportamientos inestables en algunos flujos. Por ese motivo, ciertos tests pueden fallar de forma intermitente aunque la automatizacion sea correcta.

## Stack tecnologico

- Java 17
- Maven
- Appium
- Cucumber
- TestNG
- Selenium

## Requisitos previos

- JDK 17 instalado
- Maven configurado en `PATH`
- Appium Server disponible (`http://127.0.0.1:4723`)
- Android SDK y un emulador/dispositivo activo
- APK de NewPipe instalada en el dispositivo o disponible en `src/test/resources/apps/NewPipe.apk`

## Estructura del proyecto

```text
src/test/
|- java/com/qaappium/
|  |- hooks/             Ciclo de vida del driver
|  |- pages/             Page Objects
|  |- runners/           Integracion Cucumber + TestNG
|  |- stepdefinitions/   Implementacion de pasos Gherkin
|  `- utils/             Configuracion, driver y waits
`- resources/
   |- apps/              APKs de prueba
   |- features/          Escenarios .feature
   `- config.properties  Configuracion de ejecucion
```

## Configuracion

Edita `src/test/resources/config.properties` segun tu entorno:

- `deviceName`
- `platformVersion`
- `appiumServerUrl`
- `appPath` (si instalas APK en cada sesion)

Datos de la app:

- `appPackage`: `org.schabi.newpipe`
- `appActivity`: `org.schabi.newpipe.MainActivity`

Si la activity no abre correctamente:

```powershell
adb shell dumpsys window | findstr mCurrentFocus
```

## Ejecucion

```powershell
appium
mvn test
```

## Reportes

- Cucumber HTML: `target/cucumber-reports/cucumber.html`
- TestNG/Surefire: `target/surefire-reports/`

## Casos de prueba

Documentacion funcional: https://app.notion.com/p/NewPipe-3b3b7787b6628090af05ec98b102d702?source=copy_link

