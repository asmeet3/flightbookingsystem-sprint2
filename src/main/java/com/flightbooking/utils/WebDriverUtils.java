package com.flightbooking.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for WebDriver operations
 */
public class WebDriverUtils {
    
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    
    public static void initializeDriver() {
        String browserName = ConfigReader.getBrowser().toLowerCase();
        boolean headless = ConfigReader.isHeadless();
        
        WebDriver webDriver = null;
        
        switch (browserName) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if (headless) {
                    chromeOptions.addArguments("--headless");
                }
                chromeOptions.addArguments("--disable-gpu");
                chromeOptions.addArguments("--window-size=1920,1080");
                chromeOptions.addArguments("--no-sandbox");
                chromeOptions.addArguments("--disable-dev-shm-usage");
                webDriver = new ChromeDriver(chromeOptions);
                break;
                
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (headless) {
                    firefoxOptions.addArguments("--headless");
                }
                webDriver = new FirefoxDriver(firefoxOptions);
                break;
                
            case "edge":
                WebDriverManager.edgedriver().setup();
                webDriver = new EdgeDriver();
                break;
                
            default:
                throw new IllegalArgumentException("Browser '" + browserName + "' is not supported");
        }
        
        driver.set(webDriver);
        setupDriver();
        LogUtils.info("WebDriver initialized successfully for browser: " + browserName);
    }
    
    private static void setupDriver() {
        WebDriver webDriver = driver.get();
        webDriver.manage().window().maximize();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getImplicitWait()));
        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigReader.getPageLoadTimeout()));
        webDriver.manage().deleteAllCookies();
    }
    
    public static WebDriver getDriver() {
        return driver.get();
    }
    
    public static void navigateToUrl(String url) {
        getDriver().get(url);
        LogUtils.info("Navigated to URL: " + url);
    }
    
    public static void closeBrowser() {
        WebDriver webDriver = driver.get();
        if (webDriver != null) {
            webDriver.quit();
            driver.remove();
            LogUtils.info("Browser closed successfully");
        }
    }
    
    public static void refreshPage() {
        getDriver().navigate().refresh();
        LogUtils.info("Page refreshed");
    }
    
    public static String getCurrentUrl() {
        return getDriver().getCurrentUrl();
    }
    
    public static String getPageTitle() {
        return getDriver().getTitle();
    }
    
    public static String getPageSource() {
        return getDriver().getPageSource();
    }
    
    public static void navigateBack() {
        getDriver().navigate().back();
        LogUtils.info("Navigated back");
    }
    
    public static void navigateForward() {
        getDriver().navigate().forward();
        LogUtils.info("Navigated forward");
    }
    
    public static String takeScreenshot() {
        return takeScreenshot("screenshot");
    }
    
    public static String takeScreenshot(String fileName) {
        try {
            TakesScreenshot takesScreenshot = (TakesScreenshot) getDriver();
            File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
            
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            String screenshotName = fileName + "_" + timestamp + ".png";
            
            File screenshotDir = new File(ConfigReader.getScreenshotsPath());
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }
            
            File destinationFile = new File(screenshotDir, screenshotName);
            FileHandler.copy(sourceFile, destinationFile);
            
            String screenshotPath = destinationFile.getAbsolutePath();
            LogUtils.info("Screenshot saved: " + screenshotPath);
            return screenshotPath;
            
        } catch (IOException e) {
            LogUtils.error("Failed to take screenshot", e);
            return null;
        }
    }
    
    public static void executeJavaScript(String script) {
        JavascriptExecutor jsExecutor = (JavascriptExecutor) getDriver();
        jsExecutor.executeScript(script);
    }
    
    public static Object executeJavaScript(String script, WebElement element) {
        JavascriptExecutor jsExecutor = (JavascriptExecutor) getDriver();
        return jsExecutor.executeScript(script, element);
    }
    
    public static void scrollToElement(WebElement element) {
        executeJavaScript("arguments[0].scrollIntoView(true);", element);
    }
    
    public static void highlightElement(WebElement element) {
        executeJavaScript("arguments[0].style.border='3px solid red'", element);
    }
    
    public static void switchToFrame(WebElement frameElement) {
        getDriver().switchTo().frame(frameElement);
        LogUtils.info("Switched to frame");
    }
    
    public static void switchToDefaultContent() {
        getDriver().switchTo().defaultContent();
        LogUtils.info("Switched to default content");
    }
    
    public static Alert switchToAlert() {
        return getDriver().switchTo().alert();
    }
    
    public static void acceptAlert() {
        switchToAlert().accept();
        LogUtils.info("Alert accepted");
    }
    
    public static void dismissAlert() {
        switchToAlert().dismiss();
        LogUtils.info("Alert dismissed");
    }
    
    public static String getAlertText() {
        return switchToAlert().getText();
    }
}