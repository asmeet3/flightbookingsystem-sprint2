package com.flightbooking.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Utility class to read configuration properties
 */
public class ConfigReader {
    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "src/test/resources/config/config.properties";
    
    static {
        loadProperties();
    }
    
    private static void loadProperties() {
        try {
            properties = new Properties();
            FileInputStream fileInputStream = new FileInputStream(CONFIG_FILE_PATH);
            properties.load(fileInputStream);
            fileInputStream.close();
        } catch (IOException e) {
            throw new RuntimeException("Configuration file not found at " + CONFIG_FILE_PATH);
        }
    }
    
    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in configuration file");
        }
        return value;
    }
    
    public static String getBrowser() {
        return getProperty("browser");
    }
    
    public static boolean isHeadless() {
        return Boolean.parseBoolean(getProperty("headless"));
    }
    
    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait"));
    }
    
    public static int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit.wait"));
    }
    
    public static int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("page.load.timeout"));
    }
    
    public static String getBaseUrl() {
        return getProperty("base.url");
    }
    
    public static String getLoginUrl() {
        return getProperty("login.url");
    }
    
    public static String getBookingUrl() {
        return getProperty("booking.url");
    }
    
    public static String getSearchUrl() {
        return getProperty("search.url");
    }
    
    public static String getEnquiryUrl() {
        return getProperty("enquiry.url");
    }
    
    public static String getValidUsername() {
        return getProperty("valid.username");
    }
    
    public static String getValidPassword() {
        return getProperty("valid.password");
    }
    
    public static String getInvalidUsername() {
        return getProperty("invalid.username");
    }
    
    public static String getInvalidPassword() {
        return getProperty("invalid.password");
    }
    
    public static String getTestDataPath() {
        return getProperty("test.data.path");
    }
    
    public static String getReportsPath() {
        return getProperty("reports.path");
    }
    
    public static String getScreenshotsPath() {
        return getProperty("screenshots.path");
    }
}