package com.qaappium.utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;

public class WaitHelper {

    private final WebDriverWait wait;

    public WaitHelper(AndroidDriver driver) {
        int seconds = Integer.parseInt(ConfigReader.get("explicitWait"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    public void untilVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void untilClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public boolean untilTextPresent(By locator, String expectedText) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, expectedText));
    }
}
