package com.flightbooking.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Utility class for logging operations
 */
public class LogUtils {
    
    private static final Logger logger = LogManager.getLogger(LogUtils.class);
    
    public static void info(String message) {
        logger.info(message);
        System.out.println("[INFO] " + message);
    }
    
    public static void debug(String message) {
        logger.debug(message);
        System.out.println("[DEBUG] " + message);
    }
    
    public static void warn(String message) {
        logger.warn(message);
        System.out.println("[WARN] " + message);
    }
    
    public static void error(String message) {
        logger.error(message);
        System.err.println("[ERROR] " + message);
    }
    
    public static void error(String message, Throwable throwable) {
        logger.error(message, throwable);
        System.err.println("[ERROR] " + message + " - " + throwable.getMessage());
    }
    
    public static void fatal(String message) {
        logger.fatal(message);
        System.err.println("[FATAL] " + message);
    }
    
    public static void fatal(String message, Throwable throwable) {
        logger.fatal(message, throwable);
        System.err.println("[FATAL] " + message + " - " + throwable.getMessage());
    }
    
    public static void startTest(String testName) {
        info("==================== STARTING TEST: " + testName + " ====================");
    }
    
    public static void endTest(String testName) {
        info("==================== ENDING TEST: " + testName + " ====================");
    }
    
    public static void step(String stepDescription) {
        info("STEP: " + stepDescription);
    }
    
    public static void pass(String message) {
        info("PASS: " + message);
    }
    
    public static void fail(String message) {
        error("FAIL: " + message);
    }
}