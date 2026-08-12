package com.qaappium.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverManager {

    private static final ThreadLocal<AndroidDriver> driverThread = new ThreadLocal<>();

    public static AndroidDriver getDriver() {
        return driverThread.get();
    }

    public static void initializeDriver() {
        UiAutomator2Options options = new UiAutomator2Options();

        String deviceName = ConfigReader.get("deviceName");
        String platformVersion = ConfigReader.get("platformVersion");
        String appPath = ConfigReader.getOptional("appPath");
        String appPackage = ConfigReader.getOptional("appPackage");
        String appActivity = ConfigReader.getOptional("appActivity");

        options.setDeviceName(deviceName);
        options.setPlatformVersion(platformVersion);

        if (appPath != null) {
            options.setApp(appPath);
        } else if (appPackage != null && appActivity != null) {
            options.setAppPackage(appPackage);
            options.setAppActivity(appActivity);
        } else {
            throw new RuntimeException(
                "[DriverManager] Configura appPath o appPackage + appActivity en config.properties"
            );
        }

        options.setNoReset(ConfigReader.getBoolean("noReset", false));
        options.setNewCommandTimeout(Duration.ofSeconds(120));

        try {
            String appiumServerUrl = ConfigReader.get("appiumServerUrl");
            AndroidDriver driver = new AndroidDriver(new URL(appiumServerUrl), options);

            int implicitWaitSeconds = Integer.parseInt(ConfigReader.get("implicitWait"));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWaitSeconds));

            if (appPackage != null && !appPackage.isBlank()) {
                // Garantiza que la app quede en foreground al iniciar cada escenario.
                driver.activateApp(appPackage);
            }

            driverThread.set(driver);
        } catch (MalformedURLException e) {
            throw new RuntimeException("[DriverManager] URL del servidor Appium invalida: " + e.getMessage(), e);
        }
    }

    public static void quitDriver() {
        AndroidDriver driver = driverThread.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                driverThread.remove();
            }
        }
    }
}
