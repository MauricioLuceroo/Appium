package com.qaappium.stepdefinitions;

import com.qaappium.pages.LivePage;
import com.qaappium.pages.VideoPlayerPage;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

public class PlayerSteps {
    static final String DEFAULT_VIDEO_NAME = "newpipe";

    @Cuando("el usuario abre el primer video de la pagina principal")
    public void openFirstVideo() {
        new LivePage().openFirstVideo();
    }
    @Entonces("puede reproducir el video encontrado")
    public void openVideo() {
        new LivePage().openFirstVideo();
    }

    @Y("rota la pantalla a horizontal y vuelve a vertical")
    public void rotateVideoAndReturnToPortrait() {
        new VideoPlayerPage().rotateLandscapeAndBackToPortrait();
    }

    @Y("puede cambiar la velocidad de reproducción del video")
    public void changeVideoPlaybackSpeed() {
        new VideoPlayerPage().changePlaybackSpeedToFastMode();
    }

}
