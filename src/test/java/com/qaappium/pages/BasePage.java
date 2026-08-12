package com.qaappium.pages;

import java.util.List;

import org.openqa.selenium.By;

import com.qaappium.utils.DriverManager;
import com.qaappium.utils.WaitHelper;

import io.appium.java_client.android.AndroidDriver;

public abstract class BasePage {

    protected final AndroidDriver driver;
    protected final WaitHelper wait;

    protected BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WaitHelper(driver);
    }

    protected void click(By locator) {
        wait.untilClickable(locator);
        driver.findElement(locator).click();
    }

    protected void sendKeys(By locator, String text) {
        wait.untilVisible(locator);
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(text);
    }


    protected String getText(By locator) {
        wait.untilVisible(locator);
        return driver.findElement(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        try {
            wait.untilVisible(locator);
            return !driver.findElements(locator).isEmpty() && driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isAnyDisplayed(By... locators) {
        for (By locator : locators) {
            if (isDisplayed(locator)) {
                return true;
            }
        }
        return false;
    }

    protected void clickFirstAvailable(By... locators) {
        for (By locator : locators) {
            if (isDisplayed(locator)) {
                click(locator);
                return;
            }
        }
        throw new IllegalStateException("No se encontro ningun elemento disponible para hacer click");
    }

    protected List findElements(By locator) {
        return driver.findElements(locator);
    }

    protected void goBack() {
        driver.navigate().back();
    }


}
