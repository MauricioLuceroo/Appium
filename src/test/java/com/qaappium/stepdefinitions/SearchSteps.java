package com.qaappium.stepdefinitions;

import com.qaappium.pages.LivePage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import org.testng.Assert;

public class SearchSteps {
    private static final String INVALID_SEARCH = "zzzz_resultado_inexistente_qa";
    private static final String DEFAULT_VIDEO_NAME = "newpipe";

    private final LivePage livePage = new LivePage();
    public String nameVideo = DEFAULT_VIDEO_NAME;

    @Cuando("realiza una búsqueda de {string}")
    public void searchVideo(String videoName) {
        nameVideo = videoName;
        livePage.searchContent(nameVideo);
    }
    @Cuando("realiza una búsqueda con texto invalido")
    public void searchInvalidVideo() {
        livePage.searchContent(INVALID_SEARCH);
    }
    @Entonces("el sistema muestra un mensaje de error indicando que no se encontraron resultados para la búsqueda realizada")
    public void verifyNoResultsMessage() {
        Assert.assertTrue(livePage.isNoResultsMessageDisplayed(), "No se mostro el mensaje de que no existen resultados para la busqueda");
    }



}


