package com.qaappium.utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;

public class WaitHelper {

    private static final int DEFAULT_EXPLICIT_WAIT_SECONDS = 6;
    private static final int POLLING_MILLIS = 250;

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public WaitHelper(AndroidDriver driver) {
        this(driver, ConfigReader.getInt("explicitWait", DEFAULT_EXPLICIT_WAIT_SECONDS));
    }

    public WaitHelper(AndroidDriver driver, int seconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        this.wait.pollingEvery(Duration.ofMillis(POLLING_MILLIS));
        this.wait.ignoring(NoSuchElementException.class);
        this.wait.ignoring(StaleElementReferenceException.class);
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

    public By untilAnyPresent(By... locators) {
        return wait.until(ignored -> {
            for (By locator : locators) {
                if (!driver.findElements(locator).isEmpty()) {
                    return locator;
                }
            }
            return null;
        });
    }
}
