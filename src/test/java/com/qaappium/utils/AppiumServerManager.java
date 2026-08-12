package com.qaappium.utils;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public final class AppiumServerManager {
    private static AppiumDriverLocalService localService;

    private AppiumServerManager() {
    }

    public static synchronized void ensureServerRunning(String serverUrl) {
        if (isServerReachable(serverUrl)) {
            return;
        }

        URI uri = URI.create(serverUrl);
        String host = uri.getHost();
        int port = uri.getPort();

        if (host == null || port <= 0) {
            throw new RuntimeException("[AppiumServerManager] appiumServerUrl invalida: " + serverUrl);
        }

        if (localService == null || !localService.isRunning()) {
            localService = new AppiumServiceBuilder()
                .withIPAddress(host)
                .usingPort(port)
                .build();
            localService.start();
        }

        if (!isServerReachable(serverUrl)) {
            throw new RuntimeException(
                "[AppiumServerManager] No se pudo iniciar Appium en " + serverUrl
                    + ". Verifica que Appium este instalado globalmente y disponible en PATH."
            );
        }
    }

    private static boolean isServerReachable(String serverUrl) {
        try {
            URL statusUrl = URI.create(serverUrl + "/status").toURL();
            HttpURLConnection connection = (HttpURLConnection) statusUrl.openConnection();
            connection.setConnectTimeout(2000);
            connection.setReadTimeout(2000);
            connection.setRequestMethod("GET");
            int statusCode = connection.getResponseCode();
            return statusCode >= 200 && statusCode < 500;
        } catch (Exception ignored) {
            return false;
        }
    }
}

