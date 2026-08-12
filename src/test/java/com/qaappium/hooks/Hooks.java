package com.qaappium.hooks;

import com.qaappium.utils.AppiumServerManager;
import com.qaappium.utils.ConfigReader;
import com.qaappium.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before(order = 0)
    public void setUp() {
        AppiumServerManager.ensureServerRunning(ConfigReader.get("appiumServerUrl"));
        DriverManager.initializeDriver();
    }

    @After(order = 0)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
