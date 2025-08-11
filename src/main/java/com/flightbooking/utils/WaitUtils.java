package com.flightbooking.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Utility class for wait operations
 */
public class WaitUtils {
    
    private static WebDriverWait getWebDriverWait() {
        return new WebDriverWait(WebDriverUtils.getDriver(), Duration.ofSeconds(ConfigReader.getExplicitWait()));
    }
    
    private static FluentWait<WebDriver> getFluentWait() {
        return new FluentWait<>(WebDriverUtils.getDriver())
                .withTimeout(Duration.ofSeconds(ConfigReader.getExplicitWait()))
                .pollingEvery(Duration.ofSeconds(1))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);
    }
    
    public static WebElement waitForElementToBeVisible(WebElement element) {
        return getWebDriverWait().until(ExpectedConditions.visibilityOf(element));
    }
    
    public static WebElement waitForElementToBeVisible(By locator) {
        return getWebDriverWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    public static WebElement waitForElementToBeClickable(WebElement element) {
        return getWebDriverWait().until(ExpectedConditions.elementToBeClickable(element));
    }
    
    public static WebElement waitForElementToBeClickable(By locator) {
        return getWebDriverWait().until(ExpectedConditions.elementToBeClickable(locator));
    }
    
    public static boolean waitForElementToBeInvisible(By locator) {
        return getWebDriverWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
    
    public static boolean waitForElementToBeInvisible(WebElement element) {
        return getWebDriverWait().until(ExpectedConditions.invisibilityOf(element));
    }
    
    public static WebElement waitForPresenceOfElement(By locator) {
        return getWebDriverWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    
    public static boolean waitForTitleContains(String title) {
        return getWebDriverWait().until(ExpectedConditions.titleContains(title));
    }
    
    public static boolean waitForTitleIs(String title) {
        return getWebDriverWait().until(ExpectedConditions.titleIs(title));
    }
    
    public static boolean waitForUrlContains(String url) {
        return getWebDriverWait().until(ExpectedConditions.urlContains(url));
    }
    
    public static boolean waitForTextToBePresentInElement(WebElement element, String text) {
        return getWebDriverWait().until(ExpectedConditions.textToBePresentInElement(element, text));
    }
    
    public static boolean waitForTextToBePresentInElementValue(WebElement element, String text) {
        return getWebDriverWait().until(ExpectedConditions.textToBePresentInElementValue(element, text));
    }
    
    public static Alert waitForAlert() {
        return getWebDriverWait().until(ExpectedConditions.alertIsPresent());
    }
    
    public static boolean waitForElementToBeSelected(WebElement element) {
        return getWebDriverWait().until(ExpectedConditions.elementToBeSelected(element));
    }
    
    public static boolean waitForElementSelectionStateToBe(WebElement element, boolean selected) {
        return getWebDriverWait().until(ExpectedConditions.elementSelectionStateToBe(element, selected));
    }
    
    public static WebElement waitForElementWithFluentWait(By locator) {
        return getFluentWait().until(driver -> driver.findElement(locator));
    }
    
    public static void waitForPageToLoad() {
        getWebDriverWait().until(webDriver -> 
            ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
    }
    
    public static void waitForAjaxToComplete() {
        getWebDriverWait().until(webDriver -> 
            ((JavascriptExecutor) webDriver).executeScript("return jQuery.active == 0"));
    }
    
    public static void hardWait(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LogUtils.error("Thread interrupted during wait", e);
        }
    }
}