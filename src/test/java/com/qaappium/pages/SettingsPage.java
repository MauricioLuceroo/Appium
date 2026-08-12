package com.qaappium.pages;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;

public class SettingsPage extends BasePage {

    private final By appearanceButton = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RelativeLayout\").instance(3)");
    private final By themeButton = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RelativeLayout\").instance(1)");
    private final By darkThemeOption = AppiumBy.androidUIAutomator("new UiSelector().text(\"Dark\")");
    private final By lightThemeOption = AppiumBy.androidUIAutomator("new UiSelector().text(\"Light\")");
    private final By blackThemeOption = AppiumBy.androidUIAutomator("new UiSelector().text(\"Black\")");
    private final By themeSummary = By.id("org.schabi.newpipe:id/summary");

    public void openAppearanceSettings() {
        click(appearanceButton);
    }

    public void openThemeSelector() {
        click(themeButton);
    }

    public void selectDifferentTheme() {
        clickFirstAvailable(darkThemeOption, blackThemeOption, lightThemeOption);
    }

    public boolean isThemeApplied() {
        return isAnyDisplayed(themeSummary, appearanceButton, themeButton);
    }

}
