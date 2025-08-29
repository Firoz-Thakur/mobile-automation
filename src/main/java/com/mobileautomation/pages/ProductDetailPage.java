package com.mobileautomation.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ProductDetailPage extends BasePage {
    
    private static final Logger logger = LogManager.getLogger(ProductDetailPage.class);
    
    // Locators
    private static final By BACK_BUTTON = By.id("test-BACK TO PRODUCTS");
    private static final By PRODUCT_NAME = By.xpath("//android.widget.TextView[contains(@resource-id,'item')] | //XCUIElementTypeStaticText[contains(@resource-id,'item')]");
    private static final By PRODUCT_PRICE = By.xpath("//android.widget.TextView[contains(@resource-id,'price')] | //XCUIElementTypeStaticText[contains(@resource-id,'price')]");
    private static final By PRODUCT_DESCRIPTION = By.xpath("//android.widget.TextView[contains(@resource-id,'desc')] | //XCUIElementTypeStaticText[contains(@resource-id,'desc')]");
    private static final By ADD_TO_CART_BUTTON = By.xpath("//android.widget.Button[contains(@text,'ADD TO CART')] | //XCUIElementTypeButton[contains(@text,'ADD TO CART')]");
    private static final By REMOVE_BUTTON = By.xpath("//android.widget.Button[contains(@text,'REMOVE')] | //XCUIElementTypeButton[contains(@text,'REMOVE')]");
    private static final By CART_ICON = By.id("test-Cart");
    
    public ProductDetailPage(AppiumDriver driver) {
        super(driver);
    }
    
    /**
     * Wait for product detail page to load
     */
    public void waitForProductDetailPageToLoad() {
        logger.info("Waiting for product detail page to load");
        waitForElementVisible(PRODUCT_NAME, 10);
        waitForElementVisible(PRODUCT_PRICE, 10);
    }
    
    /**
     * Get product name
     * @return Product name
     */
    public String getProductName() {
        try {
            return getElementText(PRODUCT_NAME);
        } catch (Exception e) {
            logger.error("Failed to get product name: " + e.getMessage());
            return "";
        }
    }
    
    /**
     * Get product price
     * @return Product price
     */
    public String getProductPrice() {
        try {
            return getElementText(PRODUCT_PRICE);
        } catch (Exception e) {
            logger.error("Failed to get product price: " + e.getMessage());
            return "";
        }
    }
    
    /**
     * Get product description
     * @return Product description
     */
    public String getProductDescription() {
        try {
            return getElementText(PRODUCT_DESCRIPTION);
        } catch (Exception e) {
            logger.error("Failed to get product description: " + e.getMessage());
            return "";
        }
    }
    
    /**
     * Add product to cart
     */
    public void addProductToCart() {
        logger.info("Adding product to cart from detail page");
        clickElement(ADD_TO_CART_BUTTON);
    }
    
    /**
     * Remove product from cart
     */
    public void removeProductFromCart() {
        logger.info("Removing product from cart from detail page");
        clickElement(REMOVE_BUTTON);
    }
    
    /**
     * Click back button to return to products page
     */
    public void clickBackButton() {
        logger.info("Clicking back button to return to products page");
        clickElement(BACK_BUTTON);
    }
    
    /**
     * Click cart icon
     */
    public void clickCartIcon() {
        logger.info("Clicking cart icon from product detail page");
        clickElement(CART_ICON);
    }
    
    /**
     * Check if product is in cart
     * @return true if product is in cart, false otherwise
     */
    public boolean isProductInCart() {
        try {
            return isElementDisplayed(REMOVE_BUTTON);
        } catch (Exception e) {
            logger.warn("Could not determine if product is in cart: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Check if add to cart button is displayed
     * @return true if displayed, false otherwise
     */
    public boolean isAddToCartButtonDisplayed() {
        return isElementDisplayed(ADD_TO_CART_BUTTON);
    }
    
    /**
     * Verify product detail page elements are present
     * @return true if all elements are present, false otherwise
     */
    public boolean verifyProductDetailPageElements() {
        try {
            boolean productNamePresent = elementExists(PRODUCT_NAME);
            boolean productPricePresent = elementExists(PRODUCT_PRICE);
            boolean backButtonPresent = elementExists(BACK_BUTTON);
            boolean cartIconPresent = elementExists(CART_ICON);
            
            logger.info("Product detail page elements - Product Name: " + productNamePresent + 
                       ", Product Price: " + productPricePresent + 
                       ", Back Button: " + backButtonPresent + 
                       ", Cart Icon: " + cartIconPresent);
            
            return productNamePresent && productPricePresent && backButtonPresent && cartIconPresent;
        } catch (Exception e) {
            logger.error("Error verifying product detail page elements: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get all product information
     * @return Array containing [name, price, description]
     */
    public String[] getAllProductInformation() {
        String[] info = new String[3];
        info[0] = getProductName();
        info[1] = getProductPrice();
        info[2] = getProductDescription();
        return info;
    }
}
