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
    private final By fullScreenButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId('org.schabi.newpipe:id/detail_duration_view')");
    private final By playButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId('org.schabi.newpipe:id/itemRoot').instance(3)");
    private final By outFullScreen = AppiumBy.androidUIAutomator("new UiSelector().resourceId('org.schabi.newpipe:id/screenRotationButton')");
    private final By channelButton = By.id("org.schabi.newpipe:id/detail_uploader_root_layout");

    //Botones de velocidad de reproduccion
    private final By playbackSpeedButton = By.id("org.schabi.newpipe:id/playbackSpeed");
    private final By tempoSeekBar = By.id("org.schabi.newpipe:id/tempoSeekbar");


    public void fullScreen() {
        click(fullScreenButton);
    }

    public void outFullScreen(){
        click(outFullScreen);
    }

    public ChannelPage openChannel() {
        click(channelButton);
        return new ChannelPage();
    }

    public void clickPlayButton() {
        click(playButton);
    }

    public void sendVideoToBackground() {
        driver.runAppInBackground(Duration.ofSeconds(2));
        driver.activateApp("org.schabi.newpipe");
    }

    public void changePlaybackSpeedToFastMode() {
        changePlaybackSpeed(0.45, 0.80);
    }

   public void changePlaybackSpeed(double startPercentage, double endPercentage) {
    click(playbackSpeedButton);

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


}
