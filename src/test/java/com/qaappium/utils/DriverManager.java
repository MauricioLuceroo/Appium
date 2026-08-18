package com.qaappium.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

public final class DriverManager {

    private static final ThreadLocal<AndroidDriver> DRIVER_THREAD = new ThreadLocal<>();
    private static final int DEFAULT_IMPLICIT_WAIT_SECONDS = 10;
    private static final int DEFAULT_NEW_COMMAND_TIMEOUT_SECONDS = 120;

    private DriverManager() {
    }

    public static AndroidDriver getDriver() {
        AndroidDriver driver = DRIVER_THREAD.get();
        if (driver == null) {
            throw new IllegalStateException("[DriverManager] Driver no inicializado. Ejecuta DriverManager.initializeDriver() primero.");
        }
        return driver;
    }

    public static void initializeDriver() {
        if (DRIVER_THREAD.get() != null) {
            return;
        }

        UiAutomator2Options options = buildOptions();
        String appPackage = ConfigReader.getOptional("appPackage");

        try {
            String appiumServerUrl = ConfigReader.getRequired("appiumServerUrl");
            AndroidDriver driver = new AndroidDriver(new URL(appiumServerUrl), options);
            int implicitWaitSeconds = ConfigReader.getInt("implicitWait", DEFAULT_IMPLICIT_WAIT_SECONDS);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWaitSeconds));

            if (appPackage != null) {
                driver.activateApp(appPackage);
            }

            DRIVER_THREAD.set(driver);
        } catch (MalformedURLException e) {
            throw new IllegalStateException("[DriverManager] URL del servidor Appium invalida: " + e.getMessage(), e);
        }
    }

    public static void restartApp() {
        AndroidDriver driver = getDriver();
        String appPackage = ConfigReader.getOptional("appPackage");
        if (appPackage != null) {
            driver.terminateApp(appPackage);
            sleep(1500); // Esperar a que la app termine completamente antes de reactivarla
            driver.activateApp(appPackage);
            sleep(2000); // Esperar a que la app cargue antes de que el test interactue con ella
        }
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void quitDriver() {
        AndroidDriver driver = DRIVER_THREAD.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER_THREAD.remove();
            }
        }
    }

    private static UiAutomator2Options buildOptions() {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName(ConfigReader.getRequired("deviceName"));
        options.setPlatformVersion(ConfigReader.getRequired("platformVersion"));
        options.setCapability("autoGrantPermissions", true);

        String appPath = ConfigReader.getOptional("appPath");
        String appPackage = ConfigReader.getOptional("appPackage");
        String appActivity = ConfigReader.getOptional("appActivity");

        if (appPath != null) {
            options.setApp(resolveAppPath(appPath));
        } else if (appPackage != null && appActivity != null) {
            options.setAppPackage(appPackage);
            options.setAppActivity(appActivity);
        } else {
            throw new IllegalStateException(
                "[DriverManager] Debes configurar appPath o appPackage + appActivity en config.properties."
            );
        }

        options.setNoReset(ConfigReader.getBoolean("noReset", false));
        options.setNewCommandTimeout(Duration.ofSeconds(DEFAULT_NEW_COMMAND_TIMEOUT_SECONDS));
        return options;
    }

    private static String resolveAppPath(String configuredPath) {
        Path configured = Paths.get(configuredPath);
        if (configured.isAbsolute() && Files.exists(configured)) {
            return configured.toString();
        }

        Path fromWorkingDir = Paths.get(System.getProperty("user.dir", "")).resolve(configured).normalize();
        if (Files.exists(fromWorkingDir)) {
            return fromWorkingDir.toString();
        }

        URL resource = DriverManager.class.getClassLoader().getResource(configuredPath.replace('\\', '/'));
        if (resource != null && "file".equalsIgnoreCase(resource.getProtocol())) {
            try {
                return Paths.get(resource.toURI()).toString();
            } catch (URISyntaxException e) {
                throw new IllegalStateException("[DriverManager] appPath invalido en classpath: " + configuredPath, e);
            }
        }

        throw new IllegalStateException(
            "[DriverManager] No se encontro el APK configurado en appPath='" + configuredPath
                + "'. Verifica la ruta en config.properties o usa una ruta absoluta."
        );
    }
}
