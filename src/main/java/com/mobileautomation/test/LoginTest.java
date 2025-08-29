package com.mobileautomation.test;

import com.fasterxml.jackson.databind.JsonNode;
import org.testng.annotations.Test;
public class LoginTest extends BaseTest {
    
    @Test(groups = {"smoke","login"})
    public void testValidLogin() {
        String testName = "testValidLogin";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            waitForAppReady();
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("Login page elements should be present");
            }
            JsonNode userData = getUserData("standard_user");
            String username = userData.get("username").asText();
            String password = userData.get("password").asText();
            loginPage.login(username, password);
            if (!loginPage.isLoginSuccessful()) {
                throw new RuntimeException("Login should be successful");
            }
            if (!productsPage.verifyProductsPageElements()) {
                throw new RuntimeException("Products page should be displayed");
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
    
    @Test(groups = {"regression","login"})
    public void testInvalidLogin() {
        String testName = "testInvalidLogin";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            waitForAppReady();
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("Login page elements should be present");
            }
            JsonNode userData = getUserData("invalid_user");
            String username = userData.get("username").asText();
            String password = userData.get("password").asText();
            loginPage.login(username, password);
            if (!loginPage.isErrorMessageDisplayed()) {
                throw new RuntimeException("Error message should be displayed");
            }
            String errorMessage = loginPage.getErrorMessage();
            if (!errorMessage.contains("Epic sadface")) {
                throw new RuntimeException("Error message should contain 'Epic sadface'");
            }
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("User should remain on login page");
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
    
    @Test(groups = {"regression","login"})
    public void testLockedOutUser() {
        String testName = "testLockedOutUser";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            waitForAppReady();
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("Login page elements should be present");
            }
            JsonNode userData = getUserData("locked_out_user");
            String username = userData.get("username").asText();
            String password = userData.get("password").asText();
            loginPage.login(username, password);
            if (!loginPage.isErrorMessageDisplayed()) {
                throw new RuntimeException("Error message should be displayed");
            }
            String errorMessage = loginPage.getErrorMessage();
            if (!errorMessage.contains("locked out")) {
                throw new RuntimeException("Error message should contain 'locked out'");
            }
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("User should remain on login page");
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
    
    @Test(groups = {"negative","login"})
    public void testEmptyFieldsLogin() {
        String testName = "testEmptyFieldsLogin";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            waitForAppReady();
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("Login page elements should be present");
            }
            loginPage.clearLoginFields();
            loginPage.clickLoginButton();
            if (!loginPage.isErrorMessageDisplayed()) {
                throw new RuntimeException("Error message should be displayed");
            }
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("User should remain on login page");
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
    
    @Test(groups = {"regression","login"})
    public void testProblemUserLogin() {
        String testName = "testProblemUserLogin";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            waitForAppReady();
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("Login page elements should be present");
            }
            JsonNode userData = getUserData("problem_user");
            String username = userData.get("username").asText();
            String password = userData.get("password").asText();
            loginPage.login(username, password);
            if (!loginPage.isLoginSuccessful()) {
                throw new RuntimeException("Login should be successful");
            }
            if (!productsPage.verifyProductsPageElements()) {
                throw new RuntimeException("Products page should be displayed");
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
    
    @Test(groups = {"regression","login"})
    public void testPerformanceGlitchUserLogin() {
        String testName = "testPerformanceGlitchUserLogin";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            waitForAppReady();
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("Login page elements should be present");
            }
            JsonNode userData = getUserData("performance_glitch_user");
            String username = userData.get("username").asText();
            String password = userData.get("password").asText();
            loginPage.login(username, password);
            if (!loginPage.isLoginSuccessful()) {
                throw new RuntimeException("Login should be successful");
            }
            if (!productsPage.verifyProductsPageElements()) {
                throw new RuntimeException("Products page should be displayed");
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
    
    @Test(groups = {"smoke","login"})
    public void testLoginButtonState() {
        String testName = "testLoginButtonState";
        boolean testPassed = false;
        
        try {
            logger.info("Starting test: " + testName);
            waitForAppReady();
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("Login page elements should be present");
            }
            if (!loginPage.isLoginButtonEnabled()) {
                throw new RuntimeException("Login button should be enabled");
            }
            if (!loginPage.verifyLoginPageElements()) {
                throw new RuntimeException("Login button should be displayed");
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
