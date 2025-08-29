package com.mobileautomation.test;

import com.mobileautomation.drivers.DriverManager;
import com.mobileautomation.pages.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class BaseTest {
    
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected static final ObjectMapper objectMapper = new ObjectMapper();
    
    protected LoginPage loginPage;
    protected ProductsPage productsPage;
    protected CartPage cartPage;
    protected CheckoutPage checkoutPage;
    protected ProductDetailPage productDetailPage;
    protected MenuPage menuPage;
    
    protected JsonNode testData;
    protected String platform;
    protected String device;
    
    public void setUp(String platform, String device) {
        this.platform = platform;
        this.device = device;
        
        try {
            logger.info("Setting up test environment for platform: " + platform + ", device: " + device);
            
            DriverManager.initializeDriver(platform);
            
            loginPage = new LoginPage(DriverManager.getDriver());
            productsPage = new ProductsPage(DriverManager.getDriver());
            cartPage = new CartPage(DriverManager.getDriver());
            checkoutPage = new CheckoutPage(DriverManager.getDriver());
            productDetailPage = new ProductDetailPage(DriverManager.getDriver());
            menuPage = new MenuPage(DriverManager.getDriver());
            
            loadTestData();
            
            logger.info("Test environment setup completed successfully");
            
        } catch (Exception e) {
            logger.error("Failed to setup test environment: " + e.getMessage(), e);
            throw new RuntimeException("Test setup failed", e);
        }
    }

    @BeforeClass(alwaysRun = true)
    @Parameters({"platform", "device"})
    public void beforeClass(@Optional("android") String platform, @Optional("emulator") String device) {
        setUp(platform, device);
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        boolean passed = result.getStatus() == ITestResult.SUCCESS;
        tearDown(testName, passed);
    }
    
    public void tearDown(String testName, boolean testPassed) {
        try {
            if (!testPassed) {
                takeScreenshotOnFailure(testName);
            }
            
            logger.info("Test completed with status: " + (testPassed ? "PASS" : "FAIL"));
            
        } catch (Exception e) {
            logger.error("Error during test teardown: " + e.getMessage(), e);
        } finally {
            DriverManager.quitDriver();
        }
    }
    
    protected void loadTestData() {
        try {
            String testDataPath = "src/main/resources/testdata.json";
            testData = objectMapper.readTree(new File(testDataPath));
            logger.info("Test data loaded successfully");
        } catch (IOException e) {
            logger.error("Failed to load test data: " + e.getMessage(), e);
            throw new RuntimeException("Test data loading failed", e);
        }
    }
    
    protected void takeScreenshotOnFailure(String testName) {
        try {
            if (DriverManager.isDriverInitialized()) {
                TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();
                File screenshot = ts.getScreenshotAs(OutputType.FILE);
                
                Path screenshotsDir = Paths.get("screenshots");
                if (!Files.exists(screenshotsDir)) {
                    Files.createDirectories(screenshotsDir);
                }
                
                String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
                String filename = testName + "_" + timestamp + ".png";
                Path screenshotPath = screenshotsDir.resolve(filename);
                
                Files.copy(screenshot.toPath(), screenshotPath);
                logger.info("Screenshot saved: " + screenshotPath.toString());
            }
        } catch (Exception e) {
            logger.error("Failed to take screenshot: " + e.getMessage(), e);
        }
    }
    
    protected JsonNode getUserData(String userType) {
        return testData.get("users").get(userType);
    }
    
    protected JsonNode getCheckoutData(String checkoutType) {
        return testData.get("test_data").get("checkout").get(checkoutType);
    }
    
    protected String getExpectedMessage(String category, String messageType) {
        return testData.get("expected_messages").get(category).get(messageType).asText();
    }
    
    protected void waitForAppReady() {
        try {
            Thread.sleep(3000); // Wait for app to stabilize
            logger.info("App is ready for testing");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.warn("Interrupted while waiting for app to be ready");
        }
    }
    
    protected void resetAppState() {
        try {
            if (DriverManager.isDriverInitialized()) {
                DriverManager.quitDriver();
                DriverManager.initializeDriver(platform);
                logger.info("App restarted");
                waitForAppReady();
            }
        } catch (Exception e) {
            logger.warn("Failed to reset app state: " + e.getMessage());
        }
    }
    
    protected String getCurrentPlatform() {
        return DriverManager.getCurrentPlatform();
    }
    
    protected boolean isAndroid() {
        return "android".equalsIgnoreCase(getCurrentPlatform());
    }
    
    protected boolean isIOS() {
        return "ios".equalsIgnoreCase(getCurrentPlatform());
    }
}
