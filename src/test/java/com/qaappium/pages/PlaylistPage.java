package com.qaappium.pages;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;

public class PlaylistPage extends BasePage {

	private final By addToPlaylistButton = AppiumBy.androidUIAutomator("new UiSelector().textContains(\"playlist\")");
	private final By createPlaylistButton = AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Create\")");
	private final By playlistNameInput = By.id("org.schabi.newpipe:id/playlist_name_edit_text");
	private final By confirmPlaylistButton = AppiumBy.androidUIAutomator("new UiSelector().textMatches(\"(?i)(create|ok|save)\")");

	public void addFirstResultToPlaylist(String playlistName) {
		click(addToPlaylistButton);

		if (isDisplayed(createPlaylistButton)) {
			click(createPlaylistButton);
			sendKeys(playlistNameInput, playlistName);
			click(confirmPlaylistButton);
			return;
		}

		By existingPlaylist = AppiumBy.androidUIAutomator("new UiSelector().textContains(\"" + playlistName + "\")");
		clickFirstAvailable(existingPlaylist, confirmPlaylistButton);
	}

	public boolean isVideoVisibleInPlaylist(String expectedText) {
		By expectedVideo = By.xpath("//*[contains(@text,\"" + expectedText + "\")]");
		return isDisplayed(expectedVideo);
	}
}
