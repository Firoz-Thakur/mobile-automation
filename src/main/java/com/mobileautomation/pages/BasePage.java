package com.mobileautomation.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

public abstract class BasePage {
    
    protected static final Logger logger = LogManager.getLogger(BasePage.class);
    protected AppiumDriver driver;
    protected WebDriverWait wait;
    
    protected static final String LOADING_INDICATOR = "//android.widget.ProgressBar | //XCUIElementTypeActivityIndicator";
    protected static final String ERROR_MESSAGE = "//android.widget.TextView[contains(@text,'Error')] | //XCUIElementTypeStaticText[contains(@text,'Error')]";
    
    public BasePage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    
    protected WebElement waitForElementVisible(By locator, int timeout) {
        try {
            WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            return customWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            logger.error("Element not visible within timeout: " + locator);
            takeScreenshot("element_not_visible_" + System.currentTimeMillis());
            throw e;
        }
    }
    
    protected WebElement waitForElementClickable(By locator, int timeout) {
        try {
            WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            return customWait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (TimeoutException e) {
            logger.error("Element not clickable within timeout: " + locator);
            takeScreenshot("element_not_clickable_" + System.currentTimeMillis());
            throw e;
        }
    }
    
    protected WebElement waitForElementPresent(By locator, int timeout) {
        try {
            WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            return customWait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (TimeoutException e) {
            logger.error("Element not present within timeout: " + locator);
            takeScreenshot("element_not_present_" + System.currentTimeMillis());
            throw e;
        }
    }
    
    protected void clickElement(By locator) {
        try {
            WebElement element = waitForElementClickable(locator, 10);
            element.click();
            logger.info("Clicked element: " + locator);
        } catch (Exception e) {
            logger.error("Failed to click element: " + locator, e);
            takeScreenshot("click_failed_" + System.currentTimeMillis());
            throw e;
        }
    }
    
    protected void sendText(By locator, String text) {
        try {
            WebElement element = waitForElementVisible(locator, 10);
            element.clear();
            element.sendKeys(text);
            logger.info("Sent text '" + text + "' to element: " + locator);
        } catch (Exception e) {
            logger.error("Failed to send text to element: " + locator, e);
            takeScreenshot("send_text_failed_" + System.currentTimeMillis());
            throw e;
        }
    }
    
    protected String getElementText(By locator) {
        try {
            WebElement element = waitForElementVisible(locator, 10);
            String text = element.getText();
            logger.info("Got text '" + text + "' from element: " + locator);
            return text;
        } catch (Exception e) {
            logger.error("Failed to get text from element: " + locator, e);
            takeScreenshot("get_text_failed_" + System.currentTimeMillis());
            throw e;
        }
    }
    
    protected boolean isElementDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    protected void waitForElementToDisappear(By locator, int timeout) {
        try {
            WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            customWait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
            logger.info("Element disappeared: " + locator);
        } catch (TimeoutException e) {
            logger.warn("Element did not disappear within timeout: " + locator);
        }
    }
    
    protected void waitForLoadingToComplete() {
        try {
            By loadingLocator = By.xpath(LOADING_INDICATOR);
            if (isElementDisplayed(loadingLocator)) {
                waitForElementToDisappear(loadingLocator, 30);
                logger.info("Loading completed");
            }
        } catch (Exception e) {
            logger.warn("Error waiting for loading to complete: " + e.getMessage());
        }
    }
    
    protected void scrollToElement(By locator) {
        try {
            String platformName = String.valueOf(driver.getCapabilities().getCapability("platformName"));
            // For Android
            if (platformName != null && platformName.equalsIgnoreCase("android")) {
                String locatorString = locator.toString();
                if (locatorString.startsWith("By.id: ")) {
                    String resourceId = locatorString.replace("By.id: ", "");
                    driver.findElement(AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(" +
                        "new UiSelector().resourceId(\"" + resourceId + "\"))"));
                } else if (locatorString.startsWith("By.xpath: ")) {
                    // Fallback: try a simple swipe by text if xpath contains text()
                    driver.findElement(AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(" +
                        "new UiSelector().textContains(\"" + locatorString.replace("By.xpath: ", "") + "\"))"));
                } else {
                    // Best-effort generic scroll
                    driver.findElement(AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));
                }
            }
            // For iOS
            else if (platformName != null && platformName.equalsIgnoreCase("ios")) {
                // iOS scroll implementation
                logger.info("Scrolling to element: " + locator);
            }
        } catch (Exception e) {
            logger.warn("Failed to scroll to element: " + locator, e);
        }
    }
    
    protected void takeScreenshot(String filename) {
        try {
            File screenshot = driver.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
            String screenshotPath = "screenshots/" + filename + ".png";
            FileUtils.copyFile(screenshot, new File(screenshotPath));
            logger.info("Screenshot saved: " + screenshotPath);
        } catch (IOException e) {
            logger.error("Failed to take screenshot: " + e.getMessage(), e);
        }
    }
    
    protected void waitForPageToLoad() {
        try {
            Thread.sleep(2000); // Basic wait for page load
            waitForLoadingToComplete();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    protected List<WebElement> getAllElements(By locator) {
        try {
            return driver.findElements(locator);
        } catch (Exception e) {
            logger.error("Failed to find elements: " + locator, e);
            return null;
        }
    }
    
    protected boolean elementExists(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    protected boolean waitForText(String text, int timeout) {
        try {
            WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            return customWait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.xpath("//*[contains(text(),'" + text + "')]"), text));
        } catch (TimeoutException e) {
            logger.warn("Text '" + text + "' did not appear within timeout");
            return false;
        }
    }
    
    protected String getPageTitle() {
        try {
            return driver.getTitle();
        } catch (Exception e) {
            logger.warn("Could not get page title: " + e.getMessage());
            return "";
        }
    }
}
