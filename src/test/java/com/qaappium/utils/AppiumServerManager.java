package com.qaappium.utils;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public final class AppiumServerManager {

    private static final int STATUS_TIMEOUT_MS = 2000;
    private static final int STARTUP_RETRY_COUNT = 10;
    private static final long STARTUP_RETRY_DELAY_MS = 500L;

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

        if (!waitUntilReachable(serverUrl)) {
            throw new RuntimeException(
                "[AppiumServerManager] No se pudo iniciar Appium en " + serverUrl
                    + ". Verifica que Appium este instalado globalmente y disponible en PATH."
            );
        }
    }

    private static boolean isServerReachable(String serverUrl) {
        try {
            URL statusUrl = URI.create(normalizeServerUrl(serverUrl) + "/status").toURL();
            HttpURLConnection connection = (HttpURLConnection) statusUrl.openConnection();
            connection.setConnectTimeout(STATUS_TIMEOUT_MS);
            connection.setReadTimeout(STATUS_TIMEOUT_MS);
            connection.setRequestMethod("GET");
            int statusCode = connection.getResponseCode();
            return statusCode >= 200 && statusCode < 500;
        } catch (Exception ignored) {
            return false;
        }
    }

    private static boolean waitUntilReachable(String serverUrl) {
        for (int i = 0; i < STARTUP_RETRY_COUNT; i++) {
            if (isServerReachable(serverUrl)) {
                return true;
            }
            try {
                Thread.sleep(STARTUP_RETRY_DELAY_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        return false;
    }

    private static String normalizeServerUrl(String serverUrl) {
        return serverUrl.endsWith("/") ? serverUrl.substring(0, serverUrl.length() - 1) : serverUrl;
    }
}

