package com.mobileautomation.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Test Runner class to execute all test scenarios
 * This provides a simple way to run tests without TestNG
 */
public class TestRunner {
    
    private static final Logger logger = LogManager.getLogger(TestRunner.class);
    
    public static void main(String[] args) {
        logger.info("Starting Mobile Automation Test Suite");
        
        // Parse command line arguments
        String platform = "android"; // default
        String device = "emulator"; // default
        
        if (args.length >= 1) {
            platform = args[0];
        }
        if (args.length >= 2) {
            device = args[1];
        }
        
        logger.info("Running tests on platform: " + platform + ", device: " + device);
        
        try {
            // Run Login Tests
            runLoginTests(platform, device);
            
            // Run Product Tests
            runProductTests(platform, device);
            
            // Run Cart Tests
            runCartTests(platform, device);
            
            // Run Checkout Tests
            runCheckoutTests(platform, device);
            
            // Run Logout Tests
            runLogoutTests(platform, device);
            
            // Run Integration Tests
            runIntegrationTests(platform, device);
            
            logger.info("All test suites completed successfully!");
            
        } catch (Exception e) {
            logger.error("Test execution failed: " + e.getMessage(), e);
            System.exit(1);
        }
    }
    
    private static void runLoginTests(String platform, String device) {
        logger.info("=== Running Login Tests ===");
        
        LoginTest loginTest = new LoginTest();
        
        try {
            loginTest.setUp(platform, device);
            
            // Run all login test methods
            loginTest.testValidLogin();
            loginTest.setUp(platform, device);
            
            loginTest.testInvalidLogin();
            loginTest.setUp(platform, device);
            
            loginTest.testLockedOutUser();
            loginTest.setUp(platform, device);
            
            loginTest.testEmptyFieldsLogin();
            loginTest.setUp(platform, device);
            
            loginTest.testProblemUserLogin();
            loginTest.setUp(platform, device);
            
            loginTest.testPerformanceGlitchUserLogin();
            loginTest.setUp(platform, device);
            
            loginTest.testLoginButtonState();
            
            logger.info("Login Tests completed successfully");
            
        } catch (Exception e) {
            logger.error("Login Tests failed: " + e.getMessage(), e);
        }
    }
    
    private static void runProductTests(String platform, String device) {
        logger.info("=== Running Product Tests ===");
        
        ProductTest productTest = new ProductTest();
        
        try {
            productTest.setUp(platform, device);
            
            // Run all product test methods
            productTest.testProductCatalogDisplay();
            productTest.setUp(platform, device);
            
            productTest.testProductSorting();
            productTest.setUp(platform, device);
            
            productTest.testProductDetails();
            productTest.setUp(platform, device);
            
            productTest.testAddProductToCart();
            productTest.setUp(platform, device);
            
            productTest.testRemoveProductFromCart();
            
            logger.info("Product Tests completed successfully");
            
        } catch (Exception e) {
            logger.error("Product Tests failed: " + e.getMessage(), e);
        }
    }
    
    private static void runCartTests(String platform, String device) {
        logger.info("=== Running Cart Tests ===");
        
        CartTest cartTest = new CartTest();
        
        try {
            cartTest.setUp(platform, device);
            
            // Run all cart test methods
            cartTest.testViewCart();
            cartTest.setUp(platform, device);
            
            cartTest.testCartItemManagement();
            cartTest.setUp(platform, device);
            
            cartTest.testContinueShopping();
            cartTest.setUp(platform, device);
            
            cartTest.testEmptyCart();
            cartTest.setUp(platform, device);
            
            cartTest.testCartValidation();
            
            logger.info("Cart Tests completed successfully");
            
        } catch (Exception e) {
            logger.error("Cart Tests failed: " + e.getMessage(), e);
        }
    }
    
    private static void runCheckoutTests(String platform, String device) {
        logger.info("=== Running Checkout Tests ===");
        
        CheckoutTest checkoutTest = new CheckoutTest();
        
        try {
            checkoutTest.setUp(platform, device);
            
            // Run all checkout test methods
            checkoutTest.testSuccessfulCheckout();
            checkoutTest.setUp(platform, device);
            
            checkoutTest.testCheckoutWithEmptyForm();
            checkoutTest.setUp(platform, device);
            
            checkoutTest.testCheckoutWithEmptyCart();
            checkoutTest.setUp(platform, device);
            
            checkoutTest.testCheckoutFormValidation();
            checkoutTest.setUp(platform, device);
            
            checkoutTest.testCheckoutCancel();
            
            logger.info("Checkout Tests completed successfully");
            
        } catch (Exception e) {
            logger.error("Checkout Tests failed: " + e.getMessage(), e);
        }
    }
    
    private static void runLogoutTests(String platform, String device) {
        logger.info("=== Running Logout Tests ===");
        
        LogoutTest logoutTest = new LogoutTest();
        
        try {
            logoutTest.setUp(platform, device);
            
            // Run all logout test methods
            logoutTest.testSuccessfulLogout();
            logoutTest.setUp(platform, device);
            
            logoutTest.testLogoutFromMenu();
            logoutTest.setUp(platform, device);
            
            logoutTest.testLogoutWithCartItems();
            logoutTest.setUp(platform, device);
            
            logoutTest.testLogoutFromDifferentPages();
            logoutTest.setUp(platform, device);
            
            logoutTest.testLogoutButtonState();
            
            logger.info("Logout Tests completed successfully");
            
        } catch (Exception e) {
            logger.error("Logout Tests failed: " + e.getMessage(), e);
        }
    }
    
    private static void runIntegrationTests(String platform, String device) {
        logger.info("=== Running Integration Tests ===");
        
        IntegrationTest integrationTest = new IntegrationTest();
        
        try {
            integrationTest.setUp(platform, device);
            
            // Run all integration test methods
            integrationTest.testCompleteUserJourney();
            integrationTest.setUp(platform, device);
            
            integrationTest.testProductSortingAndSelection();
            integrationTest.setUp(platform, device);
            
            integrationTest.testCartManagementFlow();
            integrationTest.setUp(platform, device);
            
            integrationTest.testNegativeScenarios();
            
            logger.info("Integration Tests completed successfully");
            
        } catch (Exception e) {
            logger.error("Integration Tests failed: " + e.getMessage(), e);
        }
    }
    
    /**
     * Run a specific test class
     * @param testClassName Name of the test class to run
     * @param platform Platform to test on
     * @param device Device type to use
     */
    public static void runSpecificTest(String testClassName, String platform, String device) {
        logger.info("Running specific test: " + testClassName);
        
        switch (testClassName.toLowerCase()) {
            case "logintest":
                runLoginTests(platform, device);
                break;
            case "producttest":
                runProductTests(platform, device);
                break;
            case "carttest":
                runCartTests(platform, device);
                break;
            case "checkouttest":
                runCheckoutTests(platform, device);
                break;
            case "logouttest":
                runLogoutTests(platform, device);
                break;
            case "integrationtest":
                runIntegrationTests(platform, device);
                break;
            default:
                logger.error("Unknown test class: " + testClassName);
                logger.info("Available test classes: LoginTest, ProductTest, CartTest, CheckoutTest, LogoutTest, IntegrationTest");
        }
    }
}
