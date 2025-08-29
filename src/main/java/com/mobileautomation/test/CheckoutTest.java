package com.mobileautomation.test;

import com.fasterxml.jackson.databind.JsonNode;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;
public class CheckoutTest extends BaseTest {
    
    private static final Logger logger = LogManager.getLogger(CheckoutTest.class);
    
    @Test(groups = {"regression","checkout"})
    public void testSuccessfulCheckout() {
        String testName = "testSuccessfulCheckout";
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
            productsPage.clickCartIcon();
            waitForAppReady();
            cartPage.waitForCartPageToLoad();
            cartPage.clickCheckout();
            waitForAppReady();
            checkoutPage.waitForCheckoutPageToLoad();
            if (!checkoutPage.verifyCheckoutPageElements()) {
                throw new RuntimeException("Checkout page elements should be present");
            }
            JsonNode checkoutData = getCheckoutData("valid_user");
            String firstName = checkoutData.get("firstName").asText();
            String lastName = checkoutData.get("lastName").asText();
            String postalCode = checkoutData.get("postalCode").asText();
            
            checkoutPage.fillCheckoutForm(firstName, lastName, postalCode);
            checkoutPage.clickContinue();
            waitForAppReady();
            checkoutPage.waitForCheckoutOverviewPageToLoad();
            checkoutPage.clickFinish();
            waitForAppReady();
            checkoutPage.waitForCheckoutCompletePageToLoad();
            if (!checkoutPage.isCheckoutSuccessful()) {
                throw new RuntimeException("Checkout should be successful");
            }
            String successMessage = checkoutPage.getSuccessMessage();
            if (!successMessage.contains("Thank you")) {
                throw new RuntimeException("Success message should contain 'Thank you'");
            }
            checkoutPage.clickBackHome();
            waitForAppReady();
            if (!productsPage.verifyProductsPageElements()) {
                throw new RuntimeException("Should return to products page after checkout");
            }
            if (!productsPage.isCartEmpty()) {
                throw new RuntimeException("Cart should be empty after successful checkout");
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
    
    @Test(groups = {"negative","checkout"})
    public void testCheckoutWithEmptyForm() {
        String testName = "testCheckoutWithEmptyForm";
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
            cartPage.clickCheckout();
            waitForAppReady();
            checkoutPage.waitForCheckoutPageToLoad();
            if (!checkoutPage.areFormFieldsEmpty()) {
                throw new RuntimeException("Form fields should be initially empty");
            }
            checkoutPage.clickContinue();
            waitForAppReady();
            if (!checkoutPage.isErrorMessageDisplayed()) {
                throw new RuntimeException("Error message should be displayed for empty form");
            }
            if (!checkoutPage.verifyCheckoutPageElements()) {
                throw new RuntimeException("User should remain on checkout page");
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
    
    @Test(groups = {"negative","checkout"})
    public void testCheckoutWithEmptyCart() {
        String testName = "testCheckoutWithEmptyCart";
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
            logger.info("Checkout not available with empty cart");
            
            testPassed = true;
            logger.info("Test passed: " + testName);
            
        } catch (Exception e) {
            logger.error("Test failed: " + testName + " - " + e.getMessage(), e);
            testPassed = false;
        } finally {
            tearDown(testName, testPassed);
        }
    }
    
    @Test(groups = {"regression","checkout"})
    public void testCheckoutFormValidation() {
        String testName = "testCheckoutFormValidation";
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
            cartPage.clickCheckout();
            waitForAppReady();
            checkoutPage.waitForCheckoutPageToLoad();
            checkoutPage.enterFirstName("John");
            checkoutPage.clickContinue();
            waitForAppReady();
            if (!checkoutPage.isErrorMessageDisplayed()) {
                throw new RuntimeException("Error message should be displayed for incomplete form");
            }
            checkoutPage.enterFirstName("");
            checkoutPage.enterLastName("Doe");
            checkoutPage.clickContinue();
            waitForAppReady();
            if (!checkoutPage.isErrorMessageDisplayed()) {
                throw new RuntimeException("Error message should be displayed for incomplete form");
            }
            checkoutPage.enterLastName("");
            checkoutPage.enterPostalCode("12345");
            checkoutPage.clickContinue();
            waitForAppReady();
            if (!checkoutPage.isErrorMessageDisplayed()) {
                throw new RuntimeException("Error message should be displayed for incomplete form");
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
    
    @Test(groups = {"regression","checkout"})
    public void testCheckoutCancel() {
        String testName = "testCheckoutCancel";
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
            cartPage.clickCheckout();
            waitForAppReady();
            checkoutPage.waitForCheckoutPageToLoad();
            checkoutPage.clickCancel();
            waitForAppReady();
            if (!cartPage.verifyCartPageElements()) {
                throw new RuntimeException("Should return to cart page after canceling checkout");
            }
            int cartItemCount = cartPage.getCartItemCount();
            if (cartItemCount != 1) {
                throw new RuntimeException("Cart should still have 1 item after canceling checkout, but has " + cartItemCount);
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
