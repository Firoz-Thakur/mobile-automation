package com.mobileautomation.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CheckoutPage extends BasePage {
    
    private static final Logger logger = LogManager.getLogger(CheckoutPage.class);
    
    // Locators
    private static final By CHECKOUT_HEADER = By.xpath("//android.widget.TextView[@text='Checkout: Your Information'] | //XCUIElementTypeStaticText[@text='Checkout: Your Information']");
    private static final By FIRST_NAME_FIELD = By.id("test-First Name");
    private static final By LAST_NAME_FIELD = By.id("test-Last Name");
    private static final By POSTAL_CODE_FIELD = By.id("test-Zip/Postal Code");
    private static final By CONTINUE_BUTTON = By.id("test-CONTINUE");
    private static final By CANCEL_BUTTON = By.id("test-CANCEL");
    private static final By ERROR_MESSAGE = By.xpath("//android.widget.TextView[contains(@text,'Error')] | //XCUIElementTypeStaticText[contains(@text,'Error')]");
    
    // Checkout Overview Page
    private static final By CHECKOUT_OVERVIEW_HEADER = By.xpath("//android.widget.TextView[@text='Checkout: Overview'] | //XCUIElementTypeStaticText[@text='Checkout: Overview']");
    private static final By FINISH_BUTTON = By.id("test-FINISH");
    
    // Checkout Complete Page
    private static final By CHECKOUT_COMPLETE_HEADER = By.xpath("//android.widget.TextView[@text='Checkout: Complete!'] | //XCUIElementTypeStaticText[@text='Checkout: Complete!']");
    private static final By SUCCESS_MESSAGE = By.xpath("//android.widget.TextView[contains(@text,'Thank you')] | //XCUIElementTypeStaticText[contains(@text,'Thank you')]");
    private static final By BACK_HOME_BUTTON = By.id("test-BACK HOME");
    
    public CheckoutPage(AppiumDriver driver) {
        super(driver);
    }
    
    /**
     * Wait for checkout page to load
     */
    public void waitForCheckoutPageToLoad() {
        logger.info("Waiting for checkout page to load");
        waitForElementVisible(CHECKOUT_HEADER, 10);
    }
    
    /**
     * Enter first name
     * @param firstName First name to enter
     */
    public void enterFirstName(String firstName) {
        logger.info("Entering first name: " + firstName);
        sendText(FIRST_NAME_FIELD, firstName);
    }
    
    /**
     * Enter last name
     * @param lastName Last name to enter
     */
    public void enterLastName(String lastName) {
        logger.info("Entering last name: " + lastName);
        sendText(LAST_NAME_FIELD, lastName);
    }
    
    /**
     * Enter postal code
     * @param postalCode Postal code to enter
     */
    public void enterPostalCode(String postalCode) {
        logger.info("Entering postal code: " + postalCode);
        sendText(POSTAL_CODE_FIELD, postalCode);
    }
    
    /**
     * Fill checkout form with user information
     * @param firstName First name
     * @param lastName Last name
     * @param postalCode Postal code
     */
    public void fillCheckoutForm(String firstName, String lastName, String postalCode) {
        logger.info("Filling checkout form with: " + firstName + ", " + lastName + ", " + postalCode);
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }
    
    /**
     * Click continue button
     */
    public void clickContinue() {
        logger.info("Clicking continue button");
        clickElement(CONTINUE_BUTTON);
    }
    
    /**
     * Click cancel button
     */
    public void clickCancel() {
        logger.info("Clicking cancel button");
        clickElement(CANCEL_BUTTON);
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
     * Wait for checkout overview page to load
     */
    public void waitForCheckoutOverviewPageToLoad() {
        logger.info("Waiting for checkout overview page to load");
        waitForElementVisible(CHECKOUT_OVERVIEW_HEADER, 10);
    }
    
    /**
     * Click finish button
     */
    public void clickFinish() {
        logger.info("Clicking finish button");
        clickElement(FINISH_BUTTON);
    }
    
    /**
     * Wait for checkout complete page to load
     */
    public void waitForCheckoutCompletePageToLoad() {
        logger.info("Waiting for checkout complete page to load");
        waitForElementVisible(CHECKOUT_COMPLETE_HEADER, 10);
    }
    
    /**
     * Check if checkout was successful
     * @return true if successful, false otherwise
     */
    public boolean isCheckoutSuccessful() {
        try {
            return isElementDisplayed(SUCCESS_MESSAGE);
        } catch (Exception e) {
            logger.warn("Could not determine checkout success: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get success message text
     * @return Success message text
     */
    public String getSuccessMessage() {
        if (isCheckoutSuccessful()) {
            return getElementText(SUCCESS_MESSAGE);
        }
        return "";
    }
    
    /**
     * Click back home button
     */
    public void clickBackHome() {
        logger.info("Clicking back home button");
        clickElement(BACK_HOME_BUTTON);
    }
    
    /**
     * Verify checkout page elements are present
     * @return true if all elements are present, false otherwise
     */
    public boolean verifyCheckoutPageElements() {
        try {
            boolean headerPresent = elementExists(CHECKOUT_HEADER);
            boolean firstNamePresent = elementExists(FIRST_NAME_FIELD);
            boolean lastNamePresent = elementExists(LAST_NAME_FIELD);
            boolean postalCodePresent = elementExists(POSTAL_CODE_FIELD);
            boolean continueButtonPresent = elementExists(CONTINUE_BUTTON);
            boolean cancelButtonPresent = elementExists(CANCEL_BUTTON);
            
            logger.info("Checkout page elements - Header: " + headerPresent + 
                       ", First Name: " + firstNamePresent + 
                       ", Last Name: " + lastNamePresent + 
                       ", Postal Code: " + postalCodePresent + 
                       ", Continue: " + continueButtonPresent + 
                       ", Cancel: " + cancelButtonPresent);
            
            return headerPresent && firstNamePresent && lastNamePresent && 
                   postalCodePresent && continueButtonPresent && cancelButtonPresent;
        } catch (Exception e) {
            logger.error("Error verifying checkout page elements: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Check if continue button is enabled
     * @return true if enabled, false otherwise
     */
    public boolean isContinueButtonEnabled() {
        try {
            WebElement continueButton = driver.findElement(CONTINUE_BUTTON);
            return continueButton.isEnabled();
        } catch (Exception e) {
            logger.warn("Could not check continue button state: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Validate form fields are empty
     * @return true if all fields are empty, false otherwise
     */
    public boolean areFormFieldsEmpty() {
        try {
            String firstName = driver.findElement(FIRST_NAME_FIELD).getAttribute("text");
            String lastName = driver.findElement(LAST_NAME_FIELD).getAttribute("text");
            String postalCode = driver.findElement(POSTAL_CODE_FIELD).getAttribute("text");
            
            return (firstName == null || firstName.isEmpty()) &&
                   (lastName == null || lastName.isEmpty()) &&
                   (postalCode == null || postalCode.isEmpty());
        } catch (Exception e) {
            logger.warn("Could not check form field values: " + e.getMessage());
            return false;
        }
    }
}
