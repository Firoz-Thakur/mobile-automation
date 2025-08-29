package com.mobileautomation.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class CartPage extends BasePage {
    
    private static final Logger logger = LogManager.getLogger(CartPage.class);
    
    // Locators
    private static final By CART_HEADER = By.xpath("//android.widget.TextView[@text='Your Cart'] | //XCUIElementTypeStaticText[@text='Your Cart']");
    private static final By CART_ITEMS = By.xpath("//android.widget.TextView[contains(@resource-id,'item')] | //XCUIElementTypeStaticText[contains(@resource-id,'item')]");
    private static final By REMOVE_BUTTONS = By.xpath("//android.widget.Button[contains(@text,'REMOVE')] | //XCUIElementTypeButton[contains(@text,'REMOVE')]");
    private static final By CONTINUE_SHOPPING_BUTTON = By.id("test-CONTINUE SHOPPING");
    private static final By CHECKOUT_BUTTON = By.id("test-CHECKOUT");
    private static final By CART_EMPTY_MESSAGE = By.xpath("//android.widget.TextView[contains(@text,'cart is empty')] | //XCUIElementTypeStaticText[contains(@text,'cart is empty')]");
    
    public CartPage(AppiumDriver driver) {
        super(driver);
    }
    
    /**
     * Wait for cart page to load
     */
    public void waitForCartPageToLoad() {
        logger.info("Waiting for cart page to load");
        waitForElementVisible(CART_HEADER, 10);
    }
    
    /**
     * Get total number of items in cart
     * @return Number of cart items
     */
    public int getCartItemCount() {
        try {
            List<WebElement> items = getAllElements(CART_ITEMS);
            return items != null ? items.size() : 0;
        } catch (Exception e) {
            logger.error("Failed to get cart item count: " + e.getMessage());
            return 0;
        }
    }
    
    /**
     * Get cart item name by index
     * @param index Item index
     * @return Item name
     */
    public String getCartItemName(int index) {
        try {
            List<WebElement> items = getAllElements(CART_ITEMS);
            if (items != null && index < items.size()) {
                return items.get(index).getText();
            }
        } catch (Exception e) {
            logger.error("Failed to get cart item name at index " + index + ": " + e.getMessage());
        }
        return "";
    }
    
    /**
     * Remove item from cart by index
     * @param index Item index
     */
    public void removeItemFromCart(int index) {
        try {
            List<WebElement> removeButtons = getAllElements(REMOVE_BUTTONS);
            if (removeButtons != null && index < removeButtons.size()) {
                removeButtons.get(index).click();
                logger.info("Removed item at index " + index + " from cart");
                waitForPageToLoad();
            }
        } catch (Exception e) {
            logger.error("Failed to remove item from cart at index " + index + ": " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Click continue shopping button
     */
    public void clickContinueShopping() {
        logger.info("Clicking continue shopping button");
        clickElement(CONTINUE_SHOPPING_BUTTON);
    }
    
    /**
     * Click checkout button
     */
    public void clickCheckout() {
        logger.info("Clicking checkout button");
        clickElement(CHECKOUT_BUTTON);
    }
    
    /**
     * Check if cart is empty
     * @return true if cart is empty, false otherwise
     */
    public boolean isCartEmpty() {
        try {
            return isElementDisplayed(CART_EMPTY_MESSAGE) || getCartItemCount() == 0;
        } catch (Exception e) {
            logger.warn("Could not determine if cart is empty: " + e.getMessage());
            return true;
        }
    }
    
    /**
     * Verify cart page elements are present
     * @return true if all elements are present, false otherwise
     */
    public boolean verifyCartPageElements() {
        try {
            boolean headerPresent = elementExists(CART_HEADER);
            boolean checkoutButtonPresent = elementExists(CHECKOUT_BUTTON);
            boolean continueShoppingPresent = elementExists(CONTINUE_SHOPPING_BUTTON);
            
            logger.info("Cart page elements - Header: " + headerPresent + 
                       ", Checkout Button: " + checkoutButtonPresent + 
                       ", Continue Shopping: " + continueShoppingPresent);
            
            return headerPresent && checkoutButtonPresent && continueShoppingPresent;
        } catch (Exception e) {
            logger.error("Error verifying cart page elements: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get all cart item names
     * @return List of cart item names
     */
    public List<String> getAllCartItemNames() {
        try {
            List<WebElement> items = getAllElements(CART_ITEMS);
            if (items != null) {
                return items.stream()
                    .map(WebElement::getText)
                    .collect(java.util.stream.Collectors.toList());
            }
        } catch (Exception e) {
            logger.error("Failed to get all cart item names: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Clear all items from cart
     */
    public void clearCart() {
        try {
            int itemCount = getCartItemCount();
            for (int i = 0; i < itemCount; i++) {
                removeItemFromCart(0); // Always remove first item as indices change
            }
            logger.info("Cleared all items from cart");
        } catch (Exception e) {
            logger.error("Failed to clear cart: " + e.getMessage());
        }
    }
}
