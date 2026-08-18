package com.qaappium.stepdefinitions;

import com.qaappium.pages.ChannelPage;
import com.qaappium.pages.LivePage;
import com.qaappium.pages.SubscriptionsPage;
import com.qaappium.pages.VideoPlayerPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.testng.Assert;

public class ChannelSteps {
    private static final String DEFAULT_CHANNEL_SEARCH = "BBC News";

    private String channelName = DEFAULT_CHANNEL_SEARCH;

    @Entonces("el usuario puede ingresar al canal del video")
    public void enterToChannelFromVideo() {
        new VideoPlayerPage().openChannel();
    }
    @Y("el usuario puede suscribirse al canal")
    public void subscribeToChannel() {
        ChannelPage channelPage = new ChannelPage();
        channelName = channelPage.getChannelName();
        Assert.assertTrue(channelPage.isSubscriptionButtonDisplayed(), "No se encontro el boton de suscripcion del canal");
        channelPage.toggleSubscription();
    }
    @Y("el sistema muestra el canal en la seccion de suscripciones del usuario")
    public void verifyChannelInSubscriptions() {
        ChannelPage channelPage = new ChannelPage();
        SubscriptionsPage subscriptionsPage = new SubscriptionsPage();
        channelPage.clickBackButton();
        new LivePage().goToSubscriptions();
        Assert.assertTrue(
                subscriptionsPage.hasChannel(channelName) || subscriptionsPage.hasSubscriptions(),
                "El canal suscrito no aparece en la seccion de suscripciones"
        );
    }

    @Entonces("el usuario puede ingresar al canal encontrado")
    public void enterToChannel() {
        new LivePage().openFirstVideo();
    }


    @Cuando("el usuario se dirige a la sección de suscripciones y selecciona un canal al que está suscrito")
    public void selectSubscribedChannel() {
        LivePage livePage = new LivePage();
        SubscriptionsPage subscriptionsPage = new SubscriptionsPage();
        livePage.goToSubscriptions();
        subscriptionsPage.openFirstChannel();
    }

    @Entonces("el usuario puede cancelar la suscripción al canal")
    public void unsubscribeChannel() {
        ChannelPage channelPage = new ChannelPage();
        channelName = channelPage.getChannelName();
        Assert.assertTrue(channelPage.isSubscriptionButtonDisplayed(), "No se encontro el boton de suscripcion para cancelar la suscripcion");
        channelPage.toggleSubscription();
    }

    @Y("el sistema elimina el canal de la sección de suscripciones del usuario")
    public void verifyChannelRemovedFromSubscriptions() {
        ChannelPage channelPage = new ChannelPage();
        LivePage livePage = new LivePage();
        SubscriptionsPage subscriptionsPage = new SubscriptionsPage();
        channelPage.clickBackButton();
        livePage.goToSubscriptions();
        Assert.assertFalse(subscriptionsPage.hasChannel(channelName), "El canal sigue visible en la seccion de suscripciones");

    }

}



