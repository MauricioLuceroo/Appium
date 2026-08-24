package com.qaappium.pages;
import java.time.Duration;
import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;


public class VideoPlayerPage extends BasePage {
    private final By channelButton = By.id("org.schabi.newpipe:id/detail_uploader_root_layout");
    private final By createPlaylistButton = By.id("android:id/button1");
    private final By addPlayListButton = By.id("org.schabi.newpipe:id/detail_controls_playlist_append");
    private final By backgroundButton = AppiumBy.accessibilityId("Audio");
    private final By playListNameInput = By.id("org.schabi.newpipe:id/dialogEditText");
    private final By videoWindowsButton = AppiumBy.accessibilityId("Open in popup mode");
    private final By playListExistingButton = By.id("org.schabi.newpipe:id/itemThumbnailView");
    
    //Botones de velocidad de reproduccion
    private final By playbackSpeedButton =AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"org.schabi.newpipe:id/playbackSpeed\")");
    private final By tempoSeekBar = By.id("org.schabi.newpipe:id/tempoSeekbar");
    private static final int CONTROLS_RETRY_COUNT = 4;




    public void rotateLandscapeAndBackToPortrait() {
        rotateToLandscape();
        rotateToPortrait();
    }

    public ChannelPage openChannel() {
        click(channelButton);
        return new ChannelPage();
    }
    public void clickVideoWindowsButton() {
       wait.untilClickable(videoWindowsButton);
       click(videoWindowsButton);
    }
    public void tapVideoToShowControls() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
        Dimension screenSize = driver.manage().window().getSize();

        int centerX = screenSize.getWidth() / 2;
        // Usamos el 28% de la pantalla que cae directo dentro de la caja del reproductor superior
        int centerY = (int) (screenSize.getHeight() * 0.28);

        for (int attempt = 1; attempt <= CONTROLS_RETRY_COUNT; attempt++) {
            // 1. Si el botón ya está visible por un test previo, salimos directo
            if (!driver.findElements(playbackSpeedButton).isEmpty()) {
                return;
            }

            // 2. Realizamos un Tap seco vía W3C Actions
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger, 1);

            tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY));
            tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(new Pause(finger, Duration.ofMillis(50)));
            tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(Collections.singletonList(tap));

            // 3. Esperamos a que los controles respondan y el botón sea cliqueable
            try {
                shortWait.until(ExpectedConditions.elementToBeClickable(playbackSpeedButton));
                return; // Si lo encontró, terminó con éxito
            } catch (TimeoutException ignored) {
                // Reintenta en la siguiente iteración si el overlay tardó en reaccionar
            }
        }

        throw new AssertionError("No se pudo mostrar el control de velocidad tras " + CONTROLS_RETRY_COUNT + " intentos.");
    }
    public void clickPlaylistButton() {
        wait.untilClickable(addPlayListButton);
        click(addPlayListButton);
    }
    
    public void clickExistingPlaylist() {
        click(playListExistingButton);
    }

    public void addVideoToPlaylist(String playlistName) {
        clickPlaylistButton();

        By actionLocator = wait.untilAnyPresent(playListExistingButton, playListNameInput);
        if (actionLocator.equals(playListExistingButton)) {
            clickExistingPlaylist();
        }
        else {
            // Si no hay listas previas, crea una nueva con el nombre recibido.
            createNewPlaylist(playlistName);
        }
    }

    public void createNewPlaylist(String playlistName) {
        sendKeys(playListNameInput, playlistName);
        click(createPlaylistButton);
    }

   public void changePlaybackSpeed(double startPercentage, double endPercentage) {
    if (startPercentage < 0 || startPercentage > 1 || endPercentage < 0 || endPercentage > 1) {
        throw new IllegalArgumentException("Los porcentajes de velocidad deben estar entre 0 y 1.");
    }

    tapVideoToShowControls();
    wait.untilClickable(playbackSpeedButton);
    click(playbackSpeedButton);
    wait.untilVisible(tempoSeekBar);

    // Ajuste robusto: tocar directamente el punto objetivo evita depender de la velocidad previa.
    Point location = driver.findElement(tempoSeekBar).getLocation();
    Dimension size = driver.findElement(tempoSeekBar).getSize();

    int yCenter = location.getY() + (size.getHeight() / 2);
    int targetX = (int) (location.getX() + (size.getWidth() * endPercentage));

    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
    Sequence tapOnTarget = new Sequence(finger, 1);
    tapOnTarget.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), targetX, yCenter));
    tapOnTarget.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
    tapOnTarget.addAction(new Pause(finger, Duration.ofMillis(50)));
    tapOnTarget.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

    driver.perform(Collections.singletonList(tapOnTarget));
 }
    public void changePlaybackSpeedToFastMode() {
        changePlaybackSpeed(0.45, 0.80);
    }

    public void changePlaybackSpeedToDefaultMode() {
        changePlaybackSpeed(0.80, 0.45);
    }

}
