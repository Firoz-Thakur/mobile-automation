package com.mobileautomation.test;

import com.fasterxml.jackson.databind.JsonNode;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;
public class CartTest extends BaseTest {
    
    private static final Logger logger = LogManager.getLogger(CartTest.class);
    
    @Test(groups = {"smoke","cart"})
    public void testViewCart() {
        String testName = "testViewCart";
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
            waitForAppReady();
            productsPage.clickCartIcon();
            waitForAppReady();
            cartPage.waitForCartPageToLoad();
            if (!cartPage.verifyCartPageElements()) {
                throw new RuntimeException("Cart page elements should be present");
            }
            int cartItemCount = cartPage.getCartItemCount();
            if (cartItemCount != 1) {
                throw new RuntimeException("Cart should have 1 item, but has " + cartItemCount);
            }
            String cartItemName = cartPage.getCartItemName(0);
            if (cartItemName.isEmpty()) {
                throw new RuntimeException("Cart item name should be present");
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
    
    @Test(groups = {"regression","cart"})
    public void testCartItemManagement() {
        String testName = "testCartItemManagement";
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
            productsPage.addProductToCart(2);
            waitForAppReady();
            String cartCount = productsPage.getCartCount();
            if (!cartCount.equals("3")) {
                throw new RuntimeException("Cart should have 3 items, but has " + cartCount);
            }
            productsPage.clickCartIcon();
            waitForAppReady();
            cartPage.waitForCartPageToLoad();
            int cartItemCount = cartPage.getCartItemCount();
            if (cartItemCount != 3) {
                throw new RuntimeException("Cart should have 3 items, but has " + cartItemCount);
            }
            cartPage.removeItemFromCart(0);
            waitForAppReady();
            cartItemCount = cartPage.getCartItemCount();
            if (cartItemCount != 2) {
                throw new RuntimeException("Cart should have 2 items after removal, but has " + cartItemCount);
            }
            cartPage.removeItemFromCart(0);
            waitForAppReady();
            cartItemCount = cartPage.getCartItemCount();
            if (cartItemCount != 1) {
                throw new RuntimeException("Cart should have 1 item after second removal, but has " + cartItemCount);
            }
            cartPage.removeItemFromCart(0);
            waitForAppReady();
            if (!cartPage.isCartEmpty()) {
                throw new RuntimeException("Cart should be empty after removing all items");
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
    
    @Test(groups = {"regression","cart"})
    public void testContinueShopping() {
        String testName = "testContinueShopping";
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
            waitForAppReady();
            productsPage.clickCartIcon();
            waitForAppReady();
            cartPage.waitForCartPageToLoad();
            cartPage.clickContinueShopping();
            waitForAppReady();
            if (!productsPage.verifyProductsPageElements()) {
                throw new RuntimeException("Should return to products page after continue shopping");
            }
            String cartCount = productsPage.getCartCount();
            if (!cartCount.equals("1")) {
                throw new RuntimeException("Cart should still have 1 item, but has " + cartCount);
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
    
    @Test(groups = {"negative","cart"})
    public void testEmptyCart() {
        String testName = "testEmptyCart";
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
            productsPage.clickCartIcon();
            waitForAppReady();
            cartPage.waitForCartPageToLoad();
            if (!cartPage.isCartEmpty()) {
                throw new RuntimeException("Cart page should show empty state");
            }
            int cartItemCount = cartPage.getCartItemCount();
            if (cartItemCount != 0) {
                throw new RuntimeException("Cart should have 0 items, but has " + cartItemCount);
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
    
    @Test(groups = {"regression","cart"})
    public void testCartValidation() {
        String testName = "testCartValidation";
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
            String productsPageCartCount = productsPage.getCartCount();
            if (!productsPageCartCount.equals("2")) {
                throw new RuntimeException("Products page cart count should be 2, but was " + productsPageCartCount);
            }
            productsPage.clickCartIcon();
            waitForAppReady();
            cartPage.waitForCartPageToLoad();
            int cartPageItemCount = cartPage.getCartItemCount();
            if (cartPageItemCount != 2) {
                throw new RuntimeException("Cart page should show 2 items, but shows " + cartPageItemCount);
            }
            String firstItemName = cartPage.getCartItemName(0);
            String secondItemName = cartPage.getCartItemName(1);
            
            if (firstItemName.isEmpty() || secondItemName.isEmpty()) {
                throw new RuntimeException("Cart item names should be present");
            }
            if (firstItemName.equals(secondItemName)) {
                throw new RuntimeException("Cart items should have different names");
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
