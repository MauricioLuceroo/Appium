package com.qaappium.stepdefinitions;

import com.qaappium.pages.LivePage;
import com.qaappium.pages.PlaylistPage;
import com.qaappium.pages.VideoPlayerPage;
import com.qaappium.utils.DriverManager;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.testng.Assert;

public class PlaylistSteps {
    private static final String PLAYLIST_NAME = "Playlist QA";
    private static final String VIDEO_REFERENCE = "newpipe";
    LivePage livePage = new LivePage();
    VideoPlayerPage videoPlayerPage = new VideoPlayerPage();
    PlaylistPage playlistPage = new PlaylistPage();


    @Entonces("el usuario puede agregar el video a su lista de reproducción")
    public void addVideoToPlaylist() {
        videoPlayerPage.addVideoToPlaylist(PLAYLIST_NAME);
    }

    @Y("el sistema muestra el video en la sección de lista de reproducción del usuario")
    public void verifyVideoInPlaylist() {
        DriverManager.getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
        livePage.openPlaylists();
        Assert.assertTrue(
            playlistPage.isVideoVisibleInPlaylist(VIDEO_REFERENCE) || playlistPage.isVideoVisibleInPlaylist(PLAYLIST_NAME),
            "El sistema no mostro el video agregado dentro de la lista de reproduccion"
        );
    }



}
