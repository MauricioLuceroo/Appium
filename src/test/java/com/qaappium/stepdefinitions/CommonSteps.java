package com.qaappium.stepdefinitions;

import com.qaappium.pages.LivePage;
import io.cucumber.java.es.Dado;
import org.testng.Assert;


public class CommonSteps {
    private final LivePage livePage = new LivePage();


    @Dado("que el usuario se encuentra en la página principal de la aplicación NewPipe")
    public void openApp() {
        Assert.assertTrue(livePage.isLivePageDisplayed(), "La aplicación no está en la página principal (LivePage)");
    }

    // Pendientes/Revisar en este modulo:
    // - tearDownApp()
    // - manejarAlertasPermisos()
}

