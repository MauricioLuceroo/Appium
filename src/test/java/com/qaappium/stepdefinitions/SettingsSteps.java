package com.qaappium.stepdefinitions;

import com.qaappium.pages.LivePage;
import com.qaappium.pages.SettingsPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.testng.Assert;

public class SettingsSteps {
	private final LivePage livePage = new LivePage();
	private final SettingsPage settingsPage = new SettingsPage();

	@Cuando("el usuario accede a la sección de configuración de la aplicación")
	public void openSettingsSection() {
		livePage.openSettings();
	}

	@Y("el usuario cambia el tema de la aplicación a un tema diferente")
	public void changeApplicationTheme() {
		settingsPage.openAppearanceSettings();
		settingsPage.openThemeSelector();
		settingsPage.selectDifferentTheme();
	}

	@Entonces("el sistema aplica el nuevo tema seleccionado y muestra los cambios en la interfaz de usuario")
	public void verifyThemeApplied() {
		Assert.assertTrue(settingsPage.isThemeApplied(), "No se pudo validar la aplicacion del nuevo tema");
	}


	// - restaurarTemaSegunSistema()

}

