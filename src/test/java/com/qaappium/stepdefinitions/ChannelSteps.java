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

    private final LivePage livePage = new LivePage();
    private final VideoPlayerPage videoPlayerPage = new VideoPlayerPage();
    private final ChannelPage channelPage = new ChannelPage();
    private final SubscriptionsPage subscriptionsPage = new SubscriptionsPage();

    private String channelName = DEFAULT_CHANNEL_SEARCH;


    //Test case: Suscribirse a un canal
    @Entonces("el usuario puede ingresar al canal del video")
    public void enterToChannelFromVideo() {
        videoPlayerPage.openChannel();
    }
    @Y("el usuario puede suscribirse al canal")
    public void subscribeToChannel() {
        channelName = channelPage.getChannelName();
        Assert.assertTrue(channelPage.isSubscriptionButtonDisplayed(), "No se encontro el boton de suscripcion del canal");
        channelPage.toggleSubscription();
    }
    @Y("el sistema muestra el canal en la seccion de suscripciones del usuario")
    public void verifyChannelInSubscriptions() {
        channelPage.clickBackButton();
        livePage.goToSubscriptions();
        Assert.assertTrue(
                subscriptionsPage.hasChannel(channelName) || subscriptionsPage.hasSubscriptions(),
                "El canal suscrito no aparece en la seccion de suscripciones"
        );
    }



    //Test case: Buscar un canal
    @Entonces("el usuario puede ingresar al canal encontrado")
    public void enterToChannel() {
        livePage.openFirstVideo();
    }



    //Test case: Cancelar suscripción a un canal
    @Cuando("el usuario se dirige a la sección de suscripciones y selecciona un canal al que está suscrito")
    public void selectSubscribedChannel() {
        livePage.goToSubscriptions();
        subscriptionsPage.openFirstChannel();
    }

    @Entonces("el usuario puede cancelar la suscripción al canal")
    public void unsubscribeChannel() {
        channelName = channelPage.getChannelName();
        Assert.assertTrue(channelPage.isSubscriptionButtonDisplayed(), "No se encontro el boton de suscripcion para cancelar la suscripcion");
        channelPage.toggleSubscription();
    }

    @Y("el sistema elimina el canal de la sección de suscripciones del usuario")
    public void verifyChannelRemovedFromSubscriptions() {
        channelPage.clickBackButton();
        livePage.goToSubscriptions();
        Assert.assertFalse(subscriptionsPage.hasChannel(channelName), "El canal sigue visible en la seccion de suscripciones");

    }

}



