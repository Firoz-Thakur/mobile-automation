package com.mobileautomation.test;

import com.fasterxml.jackson.databind.JsonNode;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;
public class LogoutTest extends BaseTest {
    
    private static final Logger logger = LogManager.getLogger(LogoutTest.class);
    
    @Test(groups = {"smoke","logout"})
    public void testSuccessfulLogout() {
        String testName = "testSuccessfulLogout";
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
                throw new RuntimeException("Should be on products page after login");
            }
            menuPage.logout();
            waitForAppReady();
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("Should return to login page after logout");
            }
            String usernameValue = loginPage.getUsernameFieldValue();
            String passwordValue = loginPage.getPasswordFieldValue();
            
            if (!usernameValue.isEmpty() || !passwordValue.isEmpty()) {
                throw new RuntimeException("Login fields should be empty after logout");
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
    
    @Test(groups = {"regression","logout"})
    public void testLogoutFromMenu() {
        String testName = "testLogoutFromMenu";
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
                throw new RuntimeException("Should be on products page after login");
            }
            menuPage.openMenu();
            waitForAppReady();
            if (!menuPage.isMenuOpen()) {
                throw new RuntimeException("Menu should be open");
            }
            if (!menuPage.verifyMenuElements()) {
                throw new RuntimeException("Menu elements should be present");
            }
            menuPage.clickLogout();
            waitForAppReady();
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("Should return to login page after logout");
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
    
    @Test(groups = {"regression","logout"})
    public void testLogoutWithCartItems() {
        String testName = "testLogoutWithCartItems";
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
            menuPage.logout();
            waitForAppReady();
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("Should return to login page after logout");
            }
            loginPage.login(username, password);
            waitForAppReady();
            productsPage.waitForProductsPageToLoad();
            if (!productsPage.isCartEmpty()) {
                throw new RuntimeException("Cart should be empty after logout and re-login");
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
    
    @Test(groups = {"regression","logout"})
    public void testLogoutFromDifferentPages() {
        String testName = "testLogoutFromDifferentPages";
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
            menuPage.logout();
            waitForAppReady();
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("Should return to login page after logout from cart page");
            }
            loginPage.login(username, password);
            waitForAppReady();
            productsPage.waitForProductsPageToLoad();
            productsPage.clickProduct(0);
            waitForAppReady();
            productDetailPage.waitForProductDetailPageToLoad();
            menuPage.logout();
            waitForAppReady();
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("Should return to login page after logout from product detail page");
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
    
    @Test(groups = {"regression","logout"})
    public void testLogoutButtonState() {
        String testName = "testLogoutButtonState";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            
            waitForAppReady();
            JsonNode userData = getUserData("standard_user");
            String username = userData.get("username").asText();
            String password = userData.get("password").asText();
            loginPage.login(username, password);
            productsPage.waitForProductsPageToLoad();
            menuPage.openMenu();
            waitForAppReady();
            if (!menuPage.isMenuOpen()) {
                throw new RuntimeException("Menu should be open");
            }
            if (!menuPage.verifyMenuElements()) {
                throw new RuntimeException("Menu elements including logout should be present");
            }
            menuPage.closeMenu();
            waitForAppReady();
            if (menuPage.isMenuOpen()) {
                throw new RuntimeException("Menu should be closed");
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
