package com.mobileautomation.test;

import com.fasterxml.jackson.databind.JsonNode;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Integration test class for end-to-end user flows
 */
public class IntegrationTest extends BaseTest {
    
    private static final Logger logger = LogManager.getLogger(IntegrationTest.class);
    
    public void testCompleteUserJourney() {
        String testName = "testCompleteUserJourney";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            
            // Wait for app to be ready
            waitForAppReady();
            
            // Step 1: Login
            JsonNode userData = getUserData("standard_user");
            String username = userData.get("username").asText();
            String password = userData.get("password").asText();
            loginPage.login(username, password);
            
            // Wait for products page to load
            productsPage.waitForProductsPageToLoad();
            
            // Verify login was successful
            if (!productsPage.verifyProductsPageElements()) {
                throw new RuntimeException("Should be on products page after login");
            }
            
            // Step 2: Browse products
            int productCount = productsPage.getProductCount();
            if (productCount == 0) {
                throw new RuntimeException("No products should be displayed");
            }
            
            // Step 3: View product details
            String firstProductName = productsPage.getProductName(0);
            String firstProductPrice = productsPage.getProductPrice(0);
            
            if (firstProductName.isEmpty() || firstProductPrice.isEmpty()) {
                throw new RuntimeException("Product information should be available");
            }
            
            // Click on first product to view details
            productsPage.clickProduct(0);
            waitForAppReady();
            productDetailPage.waitForProductDetailPageToLoad();
            
            // Verify product detail page
            if (!productDetailPage.verifyProductDetailPageElements()) {
                throw new RuntimeException("Product detail page should be displayed");
            }
            
            // Verify product information matches
            String detailProductName = productDetailPage.getProductName();
            String detailProductPrice = productDetailPage.getProductPrice();
            
            if (!detailProductName.equals(firstProductName)) {
                throw new RuntimeException("Product name should match between list and detail view");
            }
            
            if (!detailProductPrice.equals(firstProductPrice)) {
                throw new RuntimeException("Product price should match between list and detail view");
            }
            
            // Go back to products page
            productDetailPage.clickBackButton();
            waitForAppReady();
            
            // Step 4: Add products to cart
            productsPage.addProductToCart(0);
            waitForAppReady();
            
            // Verify cart count increased
            String cartCount = productsPage.getCartCount();
            if (!cartCount.equals("1")) {
                throw new RuntimeException("Cart count should be 1, but was " + cartCount);
            }
            
            // Add second product
            productsPage.addProductToCart(1);
            waitForAppReady();
            
            // Verify cart count increased to 2
            cartCount = productsPage.getCartCount();
            if (!cartCount.equals("2")) {
                throw new RuntimeException("Cart count should be 2, but was " + cartCount);
            }
            
            // Step 5: View cart
            productsPage.clickCartIcon();
            waitForAppReady();
            cartPage.waitForCartPageToLoad();
            
            // Verify cart page
            if (!cartPage.verifyCartPageElements()) {
                throw new RuntimeException("Cart page should be displayed");
            }
            
            // Verify cart has 2 items
            int cartItemCount = cartPage.getCartItemCount();
            if (cartItemCount != 2) {
                throw new RuntimeException("Cart should have 2 items, but has " + cartItemCount);
            }
            
            // Step 6: Proceed to checkout
            cartPage.clickCheckout();
            waitForAppReady();
            checkoutPage.waitForCheckoutPageToLoad();
            
            // Verify checkout page
            if (!checkoutPage.verifyCheckoutPageElements()) {
                throw new RuntimeException("Checkout page should be displayed");
            }
            
            // Step 7: Fill checkout form
            JsonNode checkoutData = getCheckoutData("valid_user");
            String firstName = checkoutData.get("firstName").asText();
            String lastName = checkoutData.get("lastName").asText();
            String postalCode = checkoutData.get("postalCode").asText();
            
            checkoutPage.fillCheckoutForm(firstName, lastName, postalCode);
            
            // Step 8: Complete checkout
            checkoutPage.clickContinue();
            waitForAppReady();
            checkoutPage.waitForCheckoutOverviewPageToLoad();
            
            checkoutPage.clickFinish();
            waitForAppReady();
            checkoutPage.waitForCheckoutCompletePageToLoad();
            
            // Verify checkout success
            if (!checkoutPage.isCheckoutSuccessful()) {
                throw new RuntimeException("Checkout should be successful");
            }
            
            // Step 9: Return to products page
            checkoutPage.clickBackHome();
            waitForAppReady();
            
            // Verify we're back on products page
            if (!productsPage.verifyProductsPageElements()) {
                throw new RuntimeException("Should return to products page after checkout");
            }
            
            // Verify cart is empty after successful checkout
            if (!productsPage.isCartEmpty()) {
                throw new RuntimeException("Cart should be empty after successful checkout");
            }
            
            // Step 10: Logout
            menuPage.logout();
            waitForAppReady();
            
            // Verify we're back on login page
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
    
    public void testProductSortingAndSelection() {
        String testName = "testProductSortingAndSelection";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            
            // Wait for app to be ready
            waitForAppReady();
            
            // Login first
            JsonNode userData = getUserData("standard_user");
            String username = userData.get("username").asText();
            String password = userData.get("password").asText();
            loginPage.login(username, password);
            
            // Wait for products page to load
            productsPage.waitForProductsPageToLoad();
            
            // Get initial product names
            java.util.List<String> initialProductNames = productsPage.getAllProductNames();
            if (initialProductNames == null || initialProductNames.isEmpty()) {
                throw new RuntimeException("Could not get initial product names");
            }
            
            // Test sorting by name A-Z
            productsPage.sortByNameAZ();
            waitForAppReady();
            
            java.util.List<String> sortedAZNames = productsPage.getAllProductNames();
            if (sortedAZNames == null || sortedAZNames.isEmpty()) {
                throw new RuntimeException("Could not get sorted A-Z product names");
            }
            
            // Test sorting by price low to high
            productsPage.sortByPriceLowToHigh();
            waitForAppReady();
            
            java.util.List<String> sortedPriceLowNames = productsPage.getAllProductNames();
            if (sortedPriceLowNames == null || sortedPriceLowNames.isEmpty()) {
                throw new RuntimeException("Could not get sorted price low to high product names");
            }
            
            // Select a product from sorted list
            productsPage.clickProduct(0);
            waitForAppReady();
            productDetailPage.waitForProductDetailPageToLoad();
            
            // Verify product detail page
            if (!productDetailPage.verifyProductDetailPageElements()) {
                throw new RuntimeException("Product detail page should be displayed");
            }
            
            // Add product to cart from detail page
            productDetailPage.addProductToCart();
            waitForAppReady();
            
            // Verify product is in cart
            if (!productDetailPage.isProductInCart()) {
                throw new RuntimeException("Product should be in cart after adding from detail page");
            }
            
            // Go back to products page
            productDetailPage.clickBackButton();
            waitForAppReady();
            
            // Verify cart count increased
            String cartCount = productsPage.getCartCount();
            if (!cartCount.equals("1")) {
                throw new RuntimeException("Cart count should be 1, but was " + cartCount);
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
    
    public void testCartManagementFlow() {
        String testName = "testCartManagementFlow";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            
            // Wait for app to be ready
            waitForAppReady();
            
            // Login first
            JsonNode userData = getUserData("standard_user");
            String username = userData.get("username").asText();
            String password = userData.get("password").asText();
            loginPage.login(username, password);
            
            // Wait for products page to load
            productsPage.waitForProductsPageToLoad();
            
            // Add multiple products to cart
            productsPage.addProductToCart(0);
            productsPage.addProductToCart(1);
            productsPage.addProductToCart(2);
            waitForAppReady();
            
            // Verify cart count is 3
            String cartCount = productsPage.getCartCount();
            if (!cartCount.equals("3")) {
                throw new RuntimeException("Cart should have 3 items, but has " + cartCount);
            }
            
            // View cart
            productsPage.clickCartIcon();
            waitForAppReady();
            cartPage.waitForCartPageToLoad();
            
            // Verify cart has 3 items
            int cartItemCount = cartPage.getCartItemCount();
            if (cartItemCount != 3) {
                throw new RuntimeException("Cart should have 3 items, but has " + cartItemCount);
            }
            
            // Remove first item
            cartPage.removeItemFromCart(0);
            waitForAppReady();
            
            // Verify cart has 2 items
            cartItemCount = cartPage.getCartItemCount();
            if (cartItemCount != 2) {
                throw new RuntimeException("Cart should have 2 items after removal, but has " + cartItemCount);
            }
            
            // Continue shopping
            cartPage.clickContinueShopping();
            waitForAppReady();
            
            // Verify we're back on products page
            if (!productsPage.verifyProductsPageElements()) {
                throw new RuntimeException("Should return to products page after continue shopping");
            }
            
            // Verify cart still has 2 items
            cartCount = productsPage.getCartCount();
            if (!cartCount.equals("2")) {
                throw new RuntimeException("Cart should still have 2 items, but has " + cartCount);
            }
            
            // Go back to cart
            productsPage.clickCartIcon();
            waitForAppReady();
            cartPage.waitForCartPageToLoad();
            
            // Clear all items from cart
            cartPage.clearCart();
            waitForAppReady();
            
            // Verify cart is empty
            if (!cartPage.isCartEmpty()) {
                throw new RuntimeException("Cart should be empty after clearing all items");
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
    
    public void testNegativeScenarios() {
        String testName = "testNegativeScenarios";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            
            // Wait for app to be ready
            waitForAppReady();
            
            // Test 1: Invalid login
            JsonNode invalidUserData = getUserData("invalid_user");
            String invalidUsername = invalidUserData.get("username").asText();
            String invalidPassword = invalidUserData.get("password").asText();
            
            loginPage.login(invalidUsername, invalidPassword);
            
            // Verify error message is displayed
            if (!loginPage.isErrorMessageDisplayed()) {
                throw new RuntimeException("Error message should be displayed for invalid login");
            }
            
            // Test 2: Locked out user
            resetAppState();
            waitForAppReady();
            
            JsonNode lockedUserData = getUserData("locked_out_user");
            String lockedUsername = lockedUserData.get("username").asText();
            String lockedPassword = lockedUserData.get("password").asText();
            
            loginPage.login(lockedUsername, lockedPassword);
            
            // Verify locked out error message
            if (!loginPage.isErrorMessageDisplayed()) {
                throw new RuntimeException("Error message should be displayed for locked out user");
            }
            
            String errorMessage = loginPage.getErrorMessage();
            if (!errorMessage.contains("locked out")) {
                throw new RuntimeException("Error message should contain 'locked out'");
            }
            
            // Test 3: Empty login fields
            resetAppState();
            waitForAppReady();
            
            loginPage.clearLoginFields();
            loginPage.clickLoginButton();
            
            // Verify error message for empty fields
            if (!loginPage.isErrorMessageDisplayed()) {
                throw new RuntimeException("Error message should be displayed for empty login fields");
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
