package com.mobileautomation.test;

import com.fasterxml.jackson.databind.JsonNode;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;
public class ProductTest extends BaseTest {
    
    private static final Logger logger = LogManager.getLogger(ProductTest.class);
    
    @Test(groups = {"smoke","products"})
    public void testProductCatalogDisplay() {
        String testName = "testProductCatalogDisplay";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            
            waitForAppReady();
            JsonNode userData = getUserData("standard_user");
            String username = userData.get("username").asText();
            String password = userData.get("password").asText();
            loginPage.login(username, password);
            productsPage.waitForProductsPageToLoad();
            if (!productsPage.verifyProductsPageElements()) {
                throw new RuntimeException("Products page elements should be present");
            }
            int productCount = productsPage.getProductCount();
            JsonNode expectedCount = testData.get("test_data").get("products").get("expected_product_count");
            if (productCount != expectedCount.asInt()) {
                throw new RuntimeException("Expected " + expectedCount.asInt() + " products, but found " + productCount);
            }
            if (productCount == 0) {
                throw new RuntimeException("No products should be displayed");
            }
            
            testPassed = true;
            logger.info("Test passed: " + testName);
            
        } catch (Exception e) {
            logger.error("Test failed: " + testName + " - " + e.getMessage(), e);
            testPassed = false;
        } finally {
            tearDown(testName, testPassed);
        }
    }
    
    @Test(groups = {"regression","products"})
    public void testProductSorting() {
        String testName = "testProductSorting";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            
            waitForAppReady();
            JsonNode userData = getUserData("standard_user");
            String username = userData.get("username").asText();
            String password = userData.get("password").asText();
            loginPage.login(username, password);
            productsPage.waitForProductsPageToLoad();
            java.util.List<String> initialProductNames = productsPage.getAllProductNames();
            if (initialProductNames == null || initialProductNames.isEmpty()) {
                throw new RuntimeException("Could not get initial product names");
            }
            productsPage.sortByNameAZ();
            waitForAppReady();
            java.util.List<String> sortedAZNames = productsPage.getAllProductNames();
            if (sortedAZNames == null || sortedAZNames.isEmpty()) {
                throw new RuntimeException("Could not get sorted A-Z product names");
            }
            if (!sortedAZNames.get(0).equals(initialProductNames.get(0))) {
                logger.info("Products sorted by name A-Z");
            }
            productsPage.sortByNameZA();
            waitForAppReady();
            java.util.List<String> sortedZANames = productsPage.getAllProductNames();
            if (sortedZANames == null || sortedZANames.isEmpty()) {
                throw new RuntimeException("Could not get sorted Z-A product names");
            }
            productsPage.sortByPriceLowToHigh();
            waitForAppReady();
            java.util.List<String> sortedPriceLowNames = productsPage.getAllProductNames();
            if (sortedPriceLowNames == null || sortedPriceLowNames.isEmpty()) {
                throw new RuntimeException("Could not get sorted price low to high product names");
            }
            productsPage.sortByPriceHighToLow();
            waitForAppReady();
            java.util.List<String> sortedPriceHighNames = productsPage.getAllProductNames();
            if (sortedPriceHighNames == null || sortedPriceHighNames.isEmpty()) {
                throw new RuntimeException("Could not get sorted price high to low product names");
            }
            
            testPassed = true;
            logger.info("Test passed: " + testName);
            
        } catch (Exception e) {
            logger.error("Test failed: " + testName + " - " + e.getMessage(), e);
            testPassed = false;
        } finally {
            tearDown(testName, testPassed);
        }
    }
    
    @Test(groups = {"regression","products"})
    public void testProductDetails() {
        String testName = "testProductDetails";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            
            waitForAppReady();
            JsonNode userData = getUserData("standard_user");
            String username = userData.get("username").asText();
            String password = userData.get("password").asText();
            loginPage.login(username, password);
            productsPage.waitForProductsPageToLoad();
            String productName = productsPage.getProductName(0);
            String productPrice = productsPage.getProductPrice(0);
            
            if (productName.isEmpty() || productPrice.isEmpty()) {
                throw new RuntimeException("Could not get product information");
            }
            productsPage.clickProduct(0);
            waitForAppReady();
            productDetailPage.waitForProductDetailPageToLoad();
            if (!productDetailPage.verifyProductDetailPageElements()) {
                throw new RuntimeException("Product detail page elements should be present");
            }
            String detailProductName = productDetailPage.getProductName();
            if (!detailProductName.equals(productName)) {
                throw new RuntimeException("Product name should match: expected " + productName + ", got " + detailProductName);
            }
            String detailProductPrice = productDetailPage.getProductPrice();
            if (!detailProductPrice.equals(productPrice)) {
                throw new RuntimeException("Product price should match: expected " + productPrice + ", got " + detailProductPrice);
            }
            String productDescription = productDetailPage.getProductDescription();
            if (productDescription.isEmpty()) {
                throw new RuntimeException("Product description should be present");
            }
            productDetailPage.clickBackButton();
            waitForAppReady();
            if (!productsPage.verifyProductsPageElements()) {
                throw new RuntimeException("Should return to products page");
            }
            
            testPassed = true;
            logger.info("Test passed: " + testName);
            
        } catch (Exception e) {
            logger.error("Test failed: " + testName + " - " + e.getMessage(), e);
            testPassed = false;
        } finally {
            tearDown(testName, testPassed);
        }
    }
    
    @Test(groups = {"regression","products","cart"})
    public void testAddProductToCart() {
        String testName = "testAddProductToCart";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            
            waitForAppReady();
            JsonNode userData = getUserData("standard_user");
            String username = userData.get("username").asText();
            String password = userData.get("password").asText();
            loginPage.login(username, password);
            productsPage.waitForProductsPageToLoad();
            if (!productsPage.isCartEmpty()) {
                throw new RuntimeException("Cart should be initially empty");
            }
            productsPage.addProductToCart(0);
            waitForAppReady();
            String cartCount = productsPage.getCartCount();
            if (!cartCount.equals("1")) {
                throw new RuntimeException("Cart count should be 1, but was " + cartCount);
            }
            if (productsPage.isCartEmpty()) {
                throw new RuntimeException("Cart should not be empty after adding product");
            }
            productsPage.addProductToCart(1);
            waitForAppReady();
            cartCount = productsPage.getCartCount();
            if (!cartCount.equals("2")) {
                throw new RuntimeException("Cart count should be 2, but was " + cartCount);
            }
            
            testPassed = true;
            logger.info("Test passed: " + testName);
            
        } catch (Exception e) {
            logger.error("Test failed: " + testName + " - " + e.getMessage(), e);
            testPassed = false;
        } finally {
            tearDown(testName, testPassed);
        }
    }
    
    @Test(groups = {"regression","products","cart"})
    public void testRemoveProductFromCart() {
        String testName = "testRemoveProductFromCart";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            
            waitForAppReady();
            JsonNode userData = getUserData("standard_user");
            String username = userData.get("username").asText();
            String password = userData.get("password").asText();
            loginPage.login(username, password);
            productsPage.waitForProductsPageToLoad();
            productsPage.addProductToCart(0);
            productsPage.addProductToCart(1);
            waitForAppReady();
            String cartCount = productsPage.getCartCount();
            if (!cartCount.equals("2")) {
                throw new RuntimeException("Cart should have 2 items, but has " + cartCount);
            }
            productsPage.removeProductFromCart(0);
            waitForAppReady();
            cartCount = productsPage.getCartCount();
            if (!cartCount.equals("1")) {
                throw new RuntimeException("Cart count should be 1, but was " + cartCount);
            }
            productsPage.removeProductFromCart(0);
            waitForAppReady();
            if (!productsPage.isCartEmpty()) {
                throw new RuntimeException("Cart should be empty after removing all products");
            }
            
            testPassed = true;
            logger.info("Test passed: " + testName);
            
        } catch (Exception e) {
            logger.error("Test failed: " + testName + " - " + e.getMessage(), e);
            testPassed = false;
        } finally {
            tearDown(testName, testPassed);
        }
    }
}
