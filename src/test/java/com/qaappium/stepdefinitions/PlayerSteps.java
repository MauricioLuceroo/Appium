package com.qaappium.stepdefinitions;

import com.qaappium.pages.LivePage;
import com.qaappium.pages.VideoPlayerPage;
import com.qaappium.utils.DriverManager;

import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

public class PlayerSteps {
    static final String DEFAULT_VIDEO_NAME = "newpipe";

    @Cuando("el usuario abre el primer video de la pagina principal")
    public void openFirstVideo() {
        new LivePage().openFirstVideo();
    }
    @Y("rota la pantalla a horizontal y vuelve a vertical")
    public void rotateVideoAndReturnToPortrait() {
        new VideoPlayerPage().rotateLandscapeAndBackToPortrait();
    }
    @Entonces("pude reproducir el video en modo ventana")
    public void playVideoInWindowedMode() {
        new VideoPlayerPage().clickVideoWindowsButton();
    }

    @Y("salir de la aplicación con el video reproduciéndose en segundo plano")
    public void backgroundVideoPlayback() {
        String appPackage = String.valueOf(DriverManager.getDriver().getCurrentPackage());

        // Pulsa Home para mandar la app a segundo plano.
        DriverManager.getDriver().pressKey(new KeyEvent(AndroidKey.HOME));

        try {
            new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(5))
                .until(d -> !appPackage.equals(String.valueOf(DriverManager.getDriver().getCurrentPackage())));
        } catch (TimeoutException e) {
            throw new AssertionError("No se pudo enviar la app a segundo plano ni mantener el modo ventana.", e);
        }
    }


    @Y("puede cambiar la velocidad de reproducción del video")
    public void changeVideoPlaybackSpeed() {
        VideoPlayerPage videoPlayerPage = new VideoPlayerPage();
        videoPlayerPage.changePlaybackSpeedToDefaultMode();
        videoPlayerPage.changePlaybackSpeedToFastMode();
        videoPlayerPage.changePlaybackSpeedToDefaultMode();
    }

}
