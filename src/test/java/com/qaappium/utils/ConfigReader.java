package com.qaappium.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    static {
        loadProperties();
    }

    private static void loadProperties() {
        properties = new Properties();
        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException(
                    "[ConfigReader] No se encontro config.properties en src/test/resources/"
                );
            }
            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException("[ConfigReader] Error al leer config.properties: " + e.getMessage(), e);
        }
    }

    public static String get(String key) {
        String value = getOptional(key);
        if (value == null || value.isBlank()) {
            throw new RuntimeException(
                "[ConfigReader] La propiedad '" + key + "' no esta definida en config.properties"
            );
        }
        return value;
    }

    public static String getOptional(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String value = getOptional(key);
        if (value == null) {
            return defaultValue;
        }
        return Boolean.parseBoolean(value);
    }
}
