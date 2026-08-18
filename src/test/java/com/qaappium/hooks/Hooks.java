package com.qaappium.hooks;

import com.qaappium.utils.AppiumServerManager;
import com.qaappium.utils.ConfigReader;
import com.qaappium.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    @Before(order = 0)
    public void setUp() {
        AppiumServerManager.ensureServerRunning(ConfigReader.get("appiumServerUrl"));
        DriverManager.initializeDriver();
        DriverManager.restartApp();
    }

    @After(order = 0)
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            // Si el escenario fallo, intentar recuperar el driver para el siguiente test
            try {
                DriverManager.restartApp();
            } catch (Exception e) {
                // Si restartApp falla (sesion invalida), recrear el driver completamente
                DriverManager.quitDriver();
            }
        }
    }

    @AfterAll
    public static void tearDownAll() {
        DriverManager.quitDriver();
    }
}
