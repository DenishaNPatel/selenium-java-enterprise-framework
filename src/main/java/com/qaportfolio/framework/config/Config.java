package com.qaportfolio.framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.Optional;
import java.util.Properties;

public final class Config {

    private static final Properties FILE= loadFile();

    private Config() {}

    private static Properties loadFile() {
        Properties properties= new Properties();
        try (InputStream in= Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in !=null) {
                properties.load(in);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read config.properties", e);
        }
        return properties;
    }

    private  static String get(String key, String defaultValue) {
        String fromSystem= System.getProperty(key);
        if (fromSystem != null && !fromSystem.isBlank()) {
            return fromSystem.trim();
        }
        String fromEnv= System.getenv(key.toUpperCase().replace('.', '_'));
        if (fromEnv != null && !fromEnv.isBlank()) {
            return fromEnv.trim();
        }
        return FILE.getProperty(key, defaultValue).trim();
    }

    public static String baseUrl() {
        return get("base.url", "https://www.saucedemo.com/");
    }

    public static Browser browser() {
        return Browser.from(get("browser", "chrome"));
    }
    
    public static boolean headless() {
        return Boolean.parseBoolean(get("headless","false"));
    }

    public static Duration explicitWait() {
        String raw= get("wait.seconds","10");
        try {
            return Duration.ofSeconds(Long.parseLong(raw));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("wait.seconds must be a whole number but was '" +raw+ "'");
        }
    }

    public static Optional<URL> gridUrl() {
        String raw= get("grid.url","");
        if (raw.isEmpty()) {
            return Optional.empty();
        }
        try {
            return Optional.of(URI.create(raw).toURL());
        } catch (MalformedURLException | IllegalArgumentException e) {
            throw new IllegalArgumentException("grid.url is not a Valid URL: '"+raw+"'",e);
        }
    }
}
