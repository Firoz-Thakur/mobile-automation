package com.mobileautomation.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class MenuPage extends BasePage {
    
    private static final Logger logger = LogManager.getLogger(MenuPage.class);
    
    // Locators
    private static final By MENU_BUTTON = By.id("test-Menu");
    private static final By LOGOUT_LINK = By.id("test-LOGOUT");
    private static final By ABOUT_LINK = By.id("test-ABOUT");
    private static final By ALL_ITEMS_LINK = By.id("test-ALL ITEMS");
    private static final By RESET_APP_STATE_LINK = By.id("test-RESET APP STATE");
    private static final By CLOSE_MENU_BUTTON = By.id("test-Close Menu");
    
    public MenuPage(AppiumDriver driver) {
        super(driver);
    }
    
    /**
     * Click menu button to open menu
     */
    public void openMenu() {
        logger.info("Opening menu");
        clickElement(MENU_BUTTON);
    }
    
    /**
     * Click logout link
     */
    public void clickLogout() {
        logger.info("Clicking logout link");
        clickElement(LOGOUT_LINK);
    }
    
    /**
     * Click about link
     */
    public void clickAbout() {
        logger.info("Clicking about link");
        clickElement(ABOUT_LINK);
    }
    
    /**
     * Click all items link
     */
    public void clickAllItems() {
        logger.info("Clicking all items link");
        clickElement(ALL_ITEMS_LINK);
    }
    
    /**
     * Click reset app state link
     */
    public void clickResetAppState() {
        logger.info("Clicking reset app state link");
        clickElement(RESET_APP_STATE_LINK);
    }
    
    /**
     * Close menu
     */
    public void closeMenu() {
        logger.info("Closing menu");
        clickElement(CLOSE_MENU_BUTTON);
    }
    
    /**
     * Perform logout
     */
    public void logout() {
        logger.info("Performing logout");
        openMenu();
        clickLogout();
        waitForPageToLoad();
    }
    
    /**
     * Verify menu elements are present
     * @return true if all elements are present, false otherwise
     */
    public boolean verifyMenuElements() {
        try {
            openMenu();
            boolean logoutPresent = elementExists(LOGOUT_LINK);
            boolean aboutPresent = elementExists(ABOUT_LINK);
            boolean allItemsPresent = elementExists(ALL_ITEMS_LINK);
            boolean resetAppStatePresent = elementExists(RESET_APP_STATE_LINK);
            boolean closeMenuPresent = elementExists(CLOSE_MENU_BUTTON);
            
            logger.info("Menu elements - Logout: " + logoutPresent + 
                       ", About: " + aboutPresent + 
                       ", All Items: " + allItemsPresent + 
                       ", Reset App State: " + resetAppStatePresent + 
                       ", Close Menu: " + closeMenuPresent);
            
            closeMenu();
            return logoutPresent && aboutPresent && allItemsPresent && 
                   resetAppStatePresent && closeMenuPresent;
        } catch (Exception e) {
            logger.error("Error verifying menu elements: " + e.getMessage());
            try {
                closeMenu();
            } catch (Exception closeException) {
                logger.warn("Could not close menu: " + closeException.getMessage());
            }
            return false;
        }
    }
    
    /**
     * Check if menu is open
     * @return true if menu is open, false otherwise
     */
    public boolean isMenuOpen() {
        try {
            return elementExists(LOGOUT_LINK);
        } catch (Exception e) {
            return false;
        }
    }
}
