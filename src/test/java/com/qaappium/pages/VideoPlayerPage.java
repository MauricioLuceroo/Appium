package com.qaappium.pages;
import java.time.Duration;
import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import io.appium.java_client.AppiumBy;


public class VideoPlayerPage extends BasePage {
    private final By playButton = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(6)");
    private final By channelButton = By.id("org.schabi.newpipe:id/detail_uploader_root_layout");

    //Botones de velocidad de reproduccion
    private final By playbackSpeedButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"org.schabi.newpipe:id/playbackSpeed\")");
    private final By tempoSeekBar = By.id("org.schabi.newpipe:id/tempoSeekbar");
    private final By addPlayListButton = By.id("org.schabi.newpipe:id/detail_controls_playlist_append");
    private final By playListNameInput = By.id("org.schabi.newpipe:id/dialogEditText");
    private final By createPlaylistButton = By.id("android:id/button1");


    public void rotateLandscapeAndBackToPortrait() {
        rotateToLandscape();
        rotateToPortrait();
    }

    public ChannelPage openChannel() {
        click(channelButton);
        return new ChannelPage();
    }

    public void clickPlayButton() {
        click(playButton);
    }
    public void clickPlaylistButton() {
        wait.untilClickable(addPlayListButton);
        click(addPlayListButton);
    }

    public void addVideoToPlaylist() {
        click(addPlayListButton);
    }
    public void createNewPlaylist(String playlistName) {
        sendKeys(playListNameInput, playlistName);
        click(createPlaylistButton);
    }

   public void changePlaybackSpeed(double startPercentage, double endPercentage) {
    wait.untilClickable(playButton);
    clickPlayButton();
    wait.untilClickable(playbackSpeedButton);

    // 1. Obtener la posición y tamaño de la barra
    Point location = driver.findElement(tempoSeekBar).getLocation();
    Dimension size = driver.findElement(tempoSeekBar).getSize();

    // La coordenada Y siempre se mantiene en el centro vertical de la barra
    int yCenter = location.getY() + (size.getHeight() / 2);

    // 2. Calcular las posiciones X de inicio y fin dentro de la barra
    int startX = (int) (location.getX() + (size.getWidth() * startPercentage));
    int endX = (int) (location.getX() + (size.getWidth() * endPercentage));

    // 3. Crear el gesto de arrastre con W3C Actions
    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
    Sequence drag = new Sequence(finger, 1);

    // Posicionar el dedo sobre el punto inicial
    drag.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, yCenter));
    // Presionar la pantalla
    drag.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
    // Arrastrar hasta el punto final en 500 ms
    drag.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), endX, yCenter));
    // Levantar el dedo
    drag.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

    driver.perform(Collections.singletonList(drag));
}
    public void changePlaybackSpeedToFastMode() {
        changePlaybackSpeed(0.45, 0.80);
    }

}
