package com.qaappium.stepdefinitions;

import com.qaappium.pages.LivePage;
import com.qaappium.pages.SettingsPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.testng.Assert;

public class SettingsSteps {
	@Cuando("el usuario accede a la sección de configuración de la aplicación")
	public void openSettingsSection() {
		new LivePage().openSettings();
	}

	@Y("el usuario cambia el tema de la aplicación a un tema diferente")
	public void changeApplicationTheme() {
		SettingsPage settingsPage = new SettingsPage();
		settingsPage.openAppearanceSettings();
		settingsPage.openThemeSelector();
		settingsPage.selectDifferentTheme();
	}

	@Entonces("el sistema aplica el nuevo tema seleccionado y muestra los cambios en la interfaz de usuario")
	public void verifyThemeApplied() {
		SettingsPage settingsPage = new SettingsPage();
		Assert.assertTrue(settingsPage.isThemeApplied(), "No se pudo validar la aplicacion del nuevo tema");
	}


	// - restaurarTemaSegunSistema()

}

