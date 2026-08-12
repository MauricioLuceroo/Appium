package com.qaappium.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class HomePhonePage extends BasePage {
    private final By newPipeApp = AppiumBy.accessibilityId("Predicted app: NewPipe");

    public void startNewPipeApp() {
        click(newPipeApp);
    }

}
