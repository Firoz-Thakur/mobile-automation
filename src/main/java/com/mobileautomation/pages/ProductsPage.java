package com.mobileautomation.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class ProductsPage extends BasePage {
    
    private static final Logger logger = LogManager.getLogger(ProductsPage.class);
    
    // Locators
    private static final By PRODUCTS_HEADER = By.xpath("//android.widget.TextView[@text='Products'] | //XCUIElementTypeStaticText[@text='Products']");
    private static final By PRODUCT_ITEMS = By.xpath("//android.widget.TextView[contains(@resource-id,'item')] | //XCUIElementTypeStaticText[contains(@resource-id,'item')]");
    private static final By ADD_TO_CART_BUTTONS = By.xpath("//android.widget.Button[contains(@text,'ADD TO CART')] | //XCUIElementTypeButton[contains(@text,'ADD TO CART')]");
    private static final By REMOVE_BUTTONS = By.xpath("//android.widget.Button[contains(@text,'REMOVE')] | //XCUIElementTypeButton[contains(@text,'REMOVE')]");
    private static final By CART_ICON = By.id("test-Cart");
    private static final By CART_COUNT = By.xpath("//android.widget.TextView[contains(@resource-id,'cart')] | //XCUIElementTypeStaticText[contains(@resource-id,'cart')]");
    private static final By SORT_BUTTON = By.id("test-Modal Selector Button");
    private static final By SORT_OPTIONS = By.xpath("//android.widget.TextView[contains(@text,'Name') or contains(@text,'Price')] | //XCUIElementTypeStaticText[contains(@text,'Name') or contains(@text,'Price')]");
    private static final By PRODUCT_PRICES = By.xpath("//android.widget.TextView[contains(@resource-id,'price')] | //XCUIElementTypeStaticText[contains(@resource-id,'price')]");
    
    public ProductsPage(AppiumDriver driver) {
        super(driver);
    }
    
    /**
     * Wait for products page to load
     */
    public void waitForProductsPageToLoad() {
        logger.info("Waiting for products page to load");
        waitForElementVisible(PRODUCTS_HEADER, 10);
        waitForElementVisible(PRODUCT_ITEMS, 10);
    }
    
    /**
     * Get total number of products
     * @return Number of products
     */
    public int getProductCount() {
        try {
            List<WebElement> products = getAllElements(PRODUCT_ITEMS);
            return products != null ? products.size() : 0;
        } catch (Exception e) {
            logger.error("Failed to get product count: " + e.getMessage());
            return 0;
        }
    }
    
    /**
     * Get product name by index
     * @param index Product index
     * @return Product name
     */
    public String getProductName(int index) {
        try {
            List<WebElement> products = getAllElements(PRODUCT_ITEMS);
            if (products != null && index < products.size()) {
                return products.get(index).getText();
            }
        } catch (Exception e) {
            logger.error("Failed to get product name at index " + index + ": " + e.getMessage());
        }
        return "";
    }
    
    /**
     * Get product price by index
     * @param index Product index
     * @return Product price
     */
    public String getProductPrice(int index) {
        try {
            List<WebElement> prices = getAllElements(PRODUCT_PRICES);
            if (prices != null && index < prices.size()) {
                return prices.get(index).getText();
            }
        } catch (Exception e) {
            logger.error("Failed to get product price at index " + index + ": " + e.getMessage());
        }
        return "";
    }
    
    /**
     * Add product to cart by index
     * @param index Product index
     */
    public void addProductToCart(int index) {
        try {
            List<WebElement> addButtons = getAllElements(ADD_TO_CART_BUTTONS);
            if (addButtons != null && index < addButtons.size()) {
                addButtons.get(index).click();
                logger.info("Added product at index " + index + " to cart");
            }
        } catch (Exception e) {
            logger.error("Failed to add product to cart at index " + index + ": " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Remove product from cart by index
     * @param index Product index
     */
    public void removeProductFromCart(int index) {
        try {
            List<WebElement> removeButtons = getAllElements(REMOVE_BUTTONS);
            if (removeButtons != null && index < removeButtons.size()) {
                removeButtons.get(index).click();
                logger.info("Removed product at index " + index + " from cart");
            }
        } catch (Exception e) {
            logger.error("Failed to remove product from cart at index " + index + ": " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Click on cart icon
     */
    public void clickCartIcon() {
        logger.info("Clicking cart icon");
        clickElement(CART_ICON);
    }
    
    /**
     * Get cart count
     * @return Cart count
     */
    public String getCartCount() {
        try {
            if (isElementDisplayed(CART_COUNT)) {
                return getElementText(CART_COUNT);
            }
        } catch (Exception e) {
            logger.warn("Could not get cart count: " + e.getMessage());
        }
        return "0";
    }
    
    /**
     * Check if cart is empty
     * @return true if cart is empty, false otherwise
     */
    public boolean isCartEmpty() {
        String cartCount = getCartCount();
        return cartCount.equals("0") || cartCount.isEmpty();
    }
    
    /**
     * Click sort button
     */
    public void clickSortButton() {
        logger.info("Clicking sort button");
        clickElement(SORT_BUTTON);
    }
    
    /**
     * Sort products by name (A to Z)
     */
    public void sortByNameAZ() {
        try {
            clickSortButton();
            List<WebElement> sortOptions = getAllElements(SORT_OPTIONS);
            for (WebElement option : sortOptions) {
                if (option.getText().contains("Name (A to Z)")) {
                    option.click();
                    logger.info("Sorted products by name (A to Z)");
                    break;
                }
            }
        } catch (Exception e) {
            logger.error("Failed to sort by name A-Z: " + e.getMessage());
        }
    }
    
    /**
     * Sort products by name (Z to A)
     */
    public void sortByNameZA() {
        try {
            clickSortButton();
            List<WebElement> sortOptions = getAllElements(SORT_OPTIONS);
            for (WebElement option : sortOptions) {
                if (option.getText().contains("Name (Z to A)")) {
                    option.click();
                    logger.info("Sorted products by name (Z to A)");
                    break;
                }
            }
        } catch (Exception e) {
            logger.error("Failed to sort by name Z-A: " + e.getMessage());
        }
    }
    
    /**
     * Sort products by price (low to high)
     */
    public void sortByPriceLowToHigh() {
        try {
            clickSortButton();
            List<WebElement> sortOptions = getAllElements(SORT_OPTIONS);
            for (WebElement option : sortOptions) {
                if (option.getText().contains("Price (low to high)")) {
                    option.click();
                    logger.info("Sorted products by price (low to high)");
                    break;
                }
            }
        } catch (Exception e) {
            logger.error("Failed to sort by price low to high: " + e.getMessage());
        }
    }
    
    /**
     * Sort products by price (high to low)
     */
    public void sortByPriceHighToLow() {
        try {
            clickSortButton();
            List<WebElement> sortOptions = getAllElements(SORT_OPTIONS);
            for (WebElement option : sortOptions) {
                if (option.getText().contains("Price (high to low)")) {
                    option.click();
                    logger.info("Sorted products by price (high to low)");
                    break;
                }
            }
        } catch (Exception e) {
            logger.error("Failed to sort by price high to low: " + e.getMessage());
        }
    }
    
    /**
     * Click on product by index to view details
     * @param index Product index
     */
    public void clickProduct(int index) {
        try {
            List<WebElement> products = getAllElements(PRODUCT_ITEMS);
            if (products != null && index < products.size()) {
                products.get(index).click();
                logger.info("Clicked on product at index " + index);
            }
        } catch (Exception e) {
            logger.error("Failed to click product at index " + index + ": " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Verify products page elements are present
     * @return true if all elements are present, false otherwise
     */
    public boolean verifyProductsPageElements() {
        try {
            boolean headerPresent = elementExists(PRODUCTS_HEADER);
            boolean productsPresent = elementExists(PRODUCT_ITEMS);
            boolean cartIconPresent = elementExists(CART_ICON);
            boolean sortButtonPresent = elementExists(SORT_BUTTON);
            
            logger.info("Products page elements - Header: " + headerPresent + 
                       ", Products: " + productsPresent + 
                       ", Cart Icon: " + cartIconPresent + 
                       ", Sort Button: " + sortButtonPresent);
            
            return headerPresent && productsPresent && cartIconPresent && sortButtonPresent;
        } catch (Exception e) {
            logger.error("Error verifying products page elements: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get all product names
     * @return List of product names
     */
    public List<String> getAllProductNames() {
        try {
            List<WebElement> products = getAllElements(PRODUCT_ITEMS);
            if (products != null) {
                return products.stream()
                    .map(WebElement::getText)
                    .collect(java.util.stream.Collectors.toList());
            }
        } catch (Exception e) {
            logger.error("Failed to get all product names: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Get all product prices
     * @return List of product prices
     */
    public List<String> getAllProductPrices() {
        try {
            List<WebElement> prices = getAllElements(PRODUCT_PRICES);
            if (prices != null) {
                return prices.stream()
                    .map(WebElement::getText)
                    .collect(java.util.stream.Collectors.toList());
            }
        } catch (Exception e) {
            logger.error("Failed to get all product prices: " + e.getMessage());
        }
        return null;
    }
}

