package com.qaappium.stepdefinitions;

import com.qaappium.pages.LivePage;
import io.cucumber.java.es.Cuando;

public class SearchSteps {
    private static final String DEFAULT_VIDEO_NAME = "newpipe";

    public String nameVideo = DEFAULT_VIDEO_NAME;

    @Cuando("realiza una búsqueda de {string}")
    public void searchVideo(String videoName) {
        nameVideo = videoName;
        new LivePage().searchContent(nameVideo);
    }
}
