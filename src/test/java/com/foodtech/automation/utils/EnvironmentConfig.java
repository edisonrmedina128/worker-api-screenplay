package com.foodtech.automation.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class EnvironmentConfig {

    private static final String DEFAULT_ENV = "local";
    private static final Properties PROPERTIES = loadProperties();

    private EnvironmentConfig() {}

    public static String workerBaseUrl() {
        return resolve("worker.base.url", "WORKER_BASE_URL");
    }

    private static String resolve(String key, String envKey) {
        String val = firstNonBlank(System.getProperty(key), System.getenv(envKey), PROPERTIES.getProperty(key));
        if (val == null || val.isBlank()) throw new IllegalStateException("Missing config: " + key);
        return val;
    }

    private static Properties loadProperties() {
        String env = firstNonBlank(System.getProperty("environment"), System.getenv("TEST_ENV"), DEFAULT_ENV);
        String path = "config/application-" + env + ".properties";
        Properties props = new Properties();
        try (InputStream in = EnvironmentConfig.class.getClassLoader().getResourceAsStream(path)) {
            if (in == null) throw new IllegalStateException("Config not found: " + path);
            props.load(in);
        } catch (IOException e) { throw new IllegalStateException("Cannot load config: " + path, e); }
        return props;
    }

    private static String firstNonBlank(String... vals) {
        for (String v : vals) if (v != null && !v.isBlank()) return v;
        return null;
    }
}
