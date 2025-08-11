package com.flightbooking.hooks;

import com.flightbooking.utils.*;
import io.cucumber.java.*;
import org.openqa.selenium.WebDriver;

/**
 * Hooks for setup and teardown operations
 */
public class Hooks {
    
    private WebDriver driver;
    
    @Before
    public void setUp(Scenario scenario) {
        LogUtils.startTest(scenario.getName());
        LogUtils.info("Initializing WebDriver for scenario: " + scenario.getName());
        
        try {
            WebDriverUtils.initializeDriver();
            driver = WebDriverUtils.getDriver();
            LogUtils.info("WebDriver initialized successfully");
        } catch (Exception e) {
            LogUtils.error("Failed to initialize WebDriver", e);
            throw new RuntimeException("WebDriver initialization failed", e);
        }
    }
    
    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                LogUtils.fail("Scenario failed: " + scenario.getName());
                
                // Take screenshot on failure
                String screenshotPath = WebDriverUtils.takeScreenshot(
                    scenario.getName().replaceAll(" ", "_") + "_FAILED");
                
                if (screenshotPath != null) {
                    LogUtils.info("Screenshot captured: " + screenshotPath);
                    // Attach screenshot to Cucumber report
                    byte[] screenshot = ((org.openqa.selenium.TakesScreenshot) driver)
                        .getScreenshotAs(org.openqa.selenium.OutputType.BYTES);
                    scenario.attach(screenshot, "image/png", "Failed Screenshot");
                }
            } else {
                LogUtils.pass("Scenario passed: " + scenario.getName());
            }
        } catch (Exception e) {
            LogUtils.error("Error during screenshot capture", e);
        } finally {
            // Close browser
            if (driver != null) {
                WebDriverUtils.closeBrowser();
                LogUtils.info("Browser closed successfully");
            }
            LogUtils.endTest(scenario.getName());
        }
    }
    
    @BeforeAll
    public static void setUpAll() {
        LogUtils.info("=== STARTING TEST EXECUTION ===");
        LogUtils.info("Test execution started at: " + java.time.LocalDateTime.now());
        
        // Create output directories
        createOutputDirectories();
    }
    
    @AfterAll
    public static void tearDownAll() {
        LogUtils.info("=== TEST EXECUTION COMPLETED ===");
        LogUtils.info("Test execution completed at: " + java.time.LocalDateTime.now());
    }
    
    private static void createOutputDirectories() {
        try {
            java.nio.file.Files.createDirectories(java.nio.file.Paths.get(ConfigReader.getReportsPath()));
            java.nio.file.Files.createDirectories(java.nio.file.Paths.get(ConfigReader.getScreenshotsPath()));
            LogUtils.info("Output directories created successfully");
        } catch (Exception e) {
            LogUtils.error("Failed to create output directories", e);
        }
    }
}