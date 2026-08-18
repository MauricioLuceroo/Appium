package com.qaappium.pages;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class LivePage extends BasePage {
    private static final int HOME_RECOVERY_MAX_ATTEMPTS = 5;

    private final By firstResult = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"org.schabi.newpipe:id/itemRoot\").instance(0)");
    private final By firstResultMoreOptions = By.xpath("(//*[@content-desc='More options'])[1]");
    private final By subscriptions = By.xpath("//android.widget.LinearLayout[@content-desc='Subscriptions']");
    private final By searchButton = AppiumBy.accessibilityId("Search");
    private final By closeVideoButton = AppiumBy.accessibilityId("Close");
    private final By secondVideo = AppiumBy.androidUIAutomator("new UiSelector().resourceId('org.schabi.newpipe:id/itemRoot').instance(1)");
    private final By searchInput = By.id("org.schabi.newpipe:id/toolbar_search_edit_text");
    private final By hamburgerMenu = AppiumBy.accessibilityId("Open Drawer");
    private final By settingsButton = AppiumBy.androidUIAutomator("new UiSelector().text(\"Settings\")");
    private final By playlistsButton = AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Playlist\")");
    private final By noResultsTitle = AppiumBy.androidUIAutomator("new UiSelector().textContains(\"No results\")");
    private final By noResultsDescription = AppiumBy.androidUIAutomator("new UiSelector().textContains(\"No videos\")");
    private final By liveHeaderTitle = AppiumBy.androidUIAutomator("new UiSelector().textContains(\"LIVE\")");

    public VideoPlayerPage openFirstVideo() {
        click(firstResult);
        return new VideoPlayerPage();
    }
    public SubscriptionsPage goToSubscriptions(){
        click(subscriptions);
        return new SubscriptionsPage();
    }
    public void clickSearch() {
        click(searchButton);
        wait.untilClickable(searchInput);
        driver.findElement(searchInput).clear();
    }
    public void searchVideo(String videoName) {
        sendKeys(searchInput, videoName);
        driver.pressKey(new KeyEvent(AndroidKey.ENTER));
    }

    public void searchContent(String contentName) {
        clickSearch();
        searchVideo(contentName);
    }

    public void closeVideo() {
        click(closeVideoButton);
    }

    public VideoPlayerPage openSecondVideo() {
        click(secondVideo);
        return new VideoPlayerPage();
    }
    public void openFirstResultMoreOptions() {
        clickFirstAvailable(firstResultMoreOptions);
    }

    public boolean isNoResultsMessageDisplayed() {
        return isAnyDisplayed(noResultsTitle, noResultsDescription);
    }


    public SettingsPage openSettings() {
        click(hamburgerMenu);
        click(settingsButton);
        return new SettingsPage();
    }

    public PlaylistPage openPlaylists() {
        click(hamburgerMenu);
        click(playlistsButton);
        return new PlaylistPage();
    }

}
