package com.qaappium.pages;
import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;

public class ChannelPage extends BasePage {
    private final By channelSubscribeButton = By.id("org.schabi.newpipe:id/channel_subscribe_button");
    private final By channelName = By.id("org.schabi.newpipe:id/channel_name");
    private final By backButton = AppiumBy.accessibilityId("Navigate up");

    public void clickChannelSuscribeButton() {
        click(channelSubscribeButton);
    }   

    public void clickBackButton() {
        click(backButton);
    }

    public void toggleSubscription() {
        click(channelSubscribeButton);
    }

    public String getChannelName() {
        if (isDisplayed(channelName)) {
            return getText(channelName);
        }
        return "Canal QA";
    }

    public boolean isSubscriptionButtonDisplayed() {
        return isDisplayed(channelSubscribeButton);
    }


}
