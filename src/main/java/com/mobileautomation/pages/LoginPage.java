package com.mobileautomation.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoginPage extends BasePage {
    
    private static final Logger logger = LogManager.getLogger(LoginPage.class);
    
    // Locators
    private static final By USERNAME_FIELD = By.id("test-Username");
    private static final By PASSWORD_FIELD = By.id("test-Password");
    private static final By LOGIN_BUTTON = By.id("test-LOGIN");
    private static final By ERROR_MESSAGE = By.xpath("//android.widget.TextView[contains(@text,'Epic sadface')] | //XCUIElementTypeStaticText[contains(@text,'Epic sadface')]");
    private static final By PRODUCTS_HEADER = By.xpath("//android.widget.TextView[@text='Products'] | //XCUIElementTypeStaticText[@text='Products']");
    
    public LoginPage(AppiumDriver driver) {
        super(driver);
    }
    
    /**
     * Enter username
     * @param username Username to enter
     */
    public void enterUsername(String username) {
        logger.info("Entering username: " + username);
        sendText(USERNAME_FIELD, username);
    }
    
    /**
     * Enter password
     * @param password Password to enter
     */
    public void enterPassword(String password) {
        logger.info("Entering password: " + password);
        sendText(PASSWORD_FIELD, password);
    }
    
    /**
     * Click login button
     */
    public void clickLoginButton() {
        logger.info("Clicking login button");
        clickElement(LOGIN_BUTTON);
    }
    
    /**
     * Perform login with credentials
     * @param username Username
     * @param password Password
     */
    public void login(String username, String password) {
        logger.info("Performing login with username: " + username);
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        waitForPageToLoad();
    }
    
    /**
     * Check if error message is displayed
     * @return true if error message is displayed, false otherwise
     */
    public boolean isErrorMessageDisplayed() {
        return isElementDisplayed(ERROR_MESSAGE);
    }
    
    /**
     * Get error message text
     * @return Error message text
     */
    public String getErrorMessage() {
        if (isErrorMessageDisplayed()) {
            return getElementText(ERROR_MESSAGE);
        }
        return "";
    }
    
    /**
     * Check if login was successful by looking for products page
     * @return true if products page is displayed, false otherwise
     */
    public boolean isLoginSuccessful() {
        try {
            return waitForElementVisible(PRODUCTS_HEADER, 10) != null;
        } catch (Exception e) {
            logger.warn("Products header not found, login may have failed");
            return false;
        }
    }
    
    /**
     * Check if user is locked out
     * @return true if locked out error is displayed, false otherwise
     */
    public boolean isUserLockedOut() {
        String errorMessage = getErrorMessage();
        return errorMessage.contains("locked out");
    }
    
    /**
     * Check if credentials are invalid
     * @return true if invalid credentials error is displayed, false otherwise
     */
    public boolean areCredentialsInvalid() {
        String errorMessage = getErrorMessage();
        return errorMessage.contains("do not match any user");
    }
    
    /**
     * Wait for login page to load
     */
    public void waitForLoginPageToLoad() {
        logger.info("Waiting for login page to load");
        waitForElementVisible(USERNAME_FIELD, 10);
        waitForElementVisible(PASSWORD_FIELD, 10);
        waitForElementVisible(LOGIN_BUTTON, 10);
    }
    
    /**
     * Clear login fields
     */
    public void clearLoginFields() {
        logger.info("Clearing login fields");
        try {
            WebElement usernameElement = driver.findElement(USERNAME_FIELD);
            WebElement passwordElement = driver.findElement(PASSWORD_FIELD);
            usernameElement.clear();
            passwordElement.clear();
        } catch (Exception e) {
            logger.warn("Failed to clear login fields: " + e.getMessage());
        }
    }
    
    /**
     * Check if login button is enabled
     * @return true if enabled, false otherwise
     */
    public boolean isLoginButtonEnabled() {
        try {
            WebElement loginButton = driver.findElement(LOGIN_BUTTON);
            return loginButton.isEnabled();
        } catch (Exception e) {
            logger.warn("Could not check login button state: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get username field value
     * @return Username field value
     */
    public String getUsernameFieldValue() {
        try {
            WebElement usernameElement = driver.findElement(USERNAME_FIELD);
            return usernameElement.getAttribute("text");
        } catch (Exception e) {
            logger.warn("Could not get username field value: " + e.getMessage());
            return "";
        }
    }
    
    /**
     * Get password field value
     * @return Password field value
     */
    public String getPasswordFieldValue() {
        try {
            WebElement passwordElement = driver.findElement(PASSWORD_FIELD);
            return passwordElement.getAttribute("text");
        } catch (Exception e) {
            logger.warn("Could not get password field value: " + e.getMessage());
            return "";
        }
    }
    
    /**
     * Verify login page elements are present
     * @return true if all elements are present, false otherwise
     */
    public boolean verifyLoginPageElements() {
        try {
            boolean usernamePresent = elementExists(USERNAME_FIELD);
            boolean passwordPresent = elementExists(PASSWORD_FIELD);
            boolean loginButtonPresent = elementExists(LOGIN_BUTTON);
            
            logger.info("Login page elements - Username: " + usernamePresent + 
                       ", Password: " + passwordPresent + 
                       ", Login Button: " + loginButtonPresent);
            
            return usernamePresent && passwordPresent && loginButtonPresent;
        } catch (Exception e) {
            logger.error("Error verifying login page elements: " + e.getMessage());
            return false;
        }
    }
}
