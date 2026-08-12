package com.qaappium.pages;
import org.openqa.selenium.By;

public class SubscriptionsPage extends BasePage {
    private final By firstChannelSubscription = By.id("org.schabi.newpipe:id/itemRoot");

    public ChannelPage openFirstChannel() {
        click(firstChannelSubscription);
        return new ChannelPage();
    }

    public boolean hasSubscriptions() {
        return !findElements(firstChannelSubscription).isEmpty();
    }

    public boolean hasChannel(String channelName) {
        By channelByName = By.xpath("//*[contains(@text,\"" + channelName + "\")]");
        return isDisplayed(channelByName);
    }

}
