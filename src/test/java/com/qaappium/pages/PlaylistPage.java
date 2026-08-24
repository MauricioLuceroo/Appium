package com.qaappium.pages;

import org.openqa.selenium.By;


import io.appium.java_client.AppiumBy;

public class PlaylistPage extends BasePage {



	public boolean isVideoVisibleInPlaylist(String expectedText) {
		By expectedVideo = By.xpath("//*[contains(@text,\"" + expectedText + "\")]");
		return isDisplayed(expectedVideo);
	}
}
