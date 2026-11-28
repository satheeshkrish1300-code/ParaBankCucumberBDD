package com.config;

import com.utils.LoggerUtils;
import java.io.InputStream;
import java.util.Properties;

public class PropertyReader {
    private static final Properties properties = new Properties();

    static {
        loadProperties("TestData/config.properties");
        loadProperties("TestData/ParaBankTestData.properties");
    }

    private static void loadProperties(String resourcePath) {
        try (InputStream input = PropertyReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (input == null) {
                throw new RuntimeException("Unable to find properties file: " + resourcePath);
            }
            properties.load(input);
            LoggerUtils.info(PropertyReader.class, "Loaded properties from: " + resourcePath);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load properties from: " + resourcePath, e);
        }
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property key not found: " + key);
        }
        return value.trim();
    }
}