package com.qaappium.stepdefinitions;

import com.qaappium.pages.LivePage;
import com.qaappium.pages.VideoPlayerPage;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

public class PlayerSteps {
    static final String DEFAULT_VIDEO_NAME = "newpipe";

    private final LivePage livePage = new LivePage();
    private final VideoPlayerPage videoView = new VideoPlayerPage();


//Test case: el usuario puede reproducir un video

    @Cuando("el usuario abre el primer video de la pagina principal")
    public void openFirstVideo() {
        livePage.openFirstVideo();
    }

    @Entonces("puede reproducir el video encontrado")
    public void openVideo() {
        livePage.openFirstVideo();
    }

    @Y("puede colocar el video en pantalla completa")
    public void fullScreenVideo() {
        videoView.fullScreen();
    }

    //Test case: el usuario puede colocar el video en segundo plano
    @Y("puede colocar el video en segundo plano")
    public void sendVideoToBackground() {
        videoView.sendVideoToBackground();
    }

    @Y("puede cambiar la velocidad de reproducción del video")
    public void changeVideoPlaybackSpeed() {
        videoView.changePlaybackSpeedToFastMode();
    }

}

