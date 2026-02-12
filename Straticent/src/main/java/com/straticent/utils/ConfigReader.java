package com.straticent.utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties props = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input != null) {
                props.load(input);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String getBaseUrl() {
        return props.getProperty("base.url", "https://dev-hy.thinkcove.com/");
    }

    public static String getEmail() {
        return props.getProperty("email", "sophiya@thinkcove.com");
    }

    public static String getPassword() {
        return props.getProperty("password", "Sophiya@123");
    }

    public static int getImplicitWait() {
        return Integer.parseInt(props.getProperty("implicit.wait", "10"));
    }

    public static int getExplicitWait() {
        return Integer.parseInt(props.getProperty("explicit.wait", "15"));
    }

    public static int getPageLoadTimeout() {
        return Integer.parseInt(props.getProperty("page.load.timeout", "30"));
    }
}
