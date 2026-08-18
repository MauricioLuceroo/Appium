package com.qaappium.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties PROPERTIES = loadProperties();

    private ConfigReader() {
    }

    private static Properties loadProperties() {
        Properties props = new Properties();
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new IllegalStateException(
                    "[ConfigReader] No se encontro config.properties en src/test/resources/."
                );
            }
            props.load(input);
            return props;
        } catch (IOException e) {
            throw new IllegalStateException("[ConfigReader] Error al leer config.properties: " + e.getMessage(), e);
        }
    }

    public static String get(String key) {
        return getRequired(key);
    }

    public static String getRequired(String key) {
        String value = getOptional(key);
        if (value == null) {
            throw new IllegalStateException("[ConfigReader] Falta la propiedad requerida: '" + key + "'.");
        }
        return value;
    }

    public static String getOptional(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null) {
            return null;
        }
        String normalized = value.trim();
        return normalized.isEmpty() ? null : normalized;
    }

    public static int getInt(String key, int defaultValue) {
        String value = getOptional(key);
        if (value == null) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalStateException("[ConfigReader] La propiedad '" + key + "' debe ser numerica.", e);
        }
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String value = getOptional(key);
        return value == null ? defaultValue : Boolean.parseBoolean(value);
    }
}
