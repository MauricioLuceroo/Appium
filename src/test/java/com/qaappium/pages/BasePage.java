package com.qaappium.pages;

import java.util.List;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.support.ui.WebDriverWait;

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
        try {
            wait.untilAnyPresent(locators);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    protected void clickFirstAvailable(By... locators) {
        By availableLocator = wait.untilAnyPresent(locators);
        click(availableLocator);
    }

    protected boolean isPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    protected List findElements(By locator) {
        return driver.findElements(locator);
    }

    protected void goBack() {
        driver.navigate().back();
    }

    protected void rotateToLandscape() {
        driver.rotate(ScreenOrientation.LANDSCAPE);
        waitForOrientation(ScreenOrientation.LANDSCAPE);
    }

    protected void rotateToPortrait() {
        driver.rotate(ScreenOrientation.PORTRAIT);
        waitForOrientation(ScreenOrientation.PORTRAIT);
    }

    private void waitForOrientation(ScreenOrientation expectedOrientation) {
        WebDriverWait orientationWait = new WebDriverWait(driver, Duration.ofSeconds(2));
        orientationWait.until(d -> driver.getOrientation() == expectedOrientation);
    }


}
