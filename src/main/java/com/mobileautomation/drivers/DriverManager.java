package com.mobileautomation.drivers;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mobileautomation.utils.AppDownloader;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class DriverManager {
    
    private static final Logger logger = LogManager.getLogger(DriverManager.class);
    private static AppiumDriver driver;
    private static Properties config;
    
    public static AppiumDriver initializeDriver(String platform) {
        try {
            loadConfiguration();
            
            if (driver != null) {
                driver.quit();
            }
            
            DesiredCapabilities capabilities = getCapabilities(platform);
            try {
                String resolvedAppPath = AppDownloader.ensureAppPresent(platform, config);
                capabilities.setCapability("app", resolvedAppPath);
            } catch (Exception e) {
                logger.warn("App auto-download/setup failed: " + e.getMessage());
            }
            URL appiumServerUrl = new URL("http://" + config.getProperty("appium.host") + 
                                        ":" + config.getProperty("appium.port") + 
                                        config.getProperty("appium.path"));
            
            switch (platform.toLowerCase()) {
                case "android":
                    driver = new AndroidDriver(appiumServerUrl, capabilities);
                    logger.info("Android driver initialized successfully");
                    break;
                case "ios":
                    driver = new IOSDriver(appiumServerUrl, capabilities);
                    logger.info("iOS driver initialized successfully");
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported platform: " + platform);
            }
            
            driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(Integer.parseInt(config.getProperty("timeout.implicit"))));
            
            logger.info("Driver initialized with capabilities: " + capabilities);
            
        } catch (Exception e) {
            logger.error("Failed to initialize driver: " + e.getMessage(), e);
            throw new RuntimeException("Driver initialization failed", e);
        }
        
        return driver;
    }
    
    private static DesiredCapabilities getAndroidCapabilities() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        
        capabilities.setCapability("platformName", config.getProperty("android.platform.name"));
        capabilities.setCapability("platformVersion", config.getProperty("android.platform.version"));
        capabilities.setCapability("deviceName", config.getProperty("android.device.name"));
        capabilities.setCapability("automationName", config.getProperty("android.automation.name"));
        capabilities.setCapability("app", config.getProperty("android.app.path"));
        capabilities.setCapability("appPackage", config.getProperty("android.app.package"));
        capabilities.setCapability("appActivity", config.getProperty("android.app.activity"));
        capabilities.setCapability("noReset", Boolean.parseBoolean(config.getProperty("android.no.reset")));
        capabilities.setCapability("fullReset", Boolean.parseBoolean(config.getProperty("android.full.reset")));
        capabilities.setCapability("autoGrantPermissions", Boolean.parseBoolean(config.getProperty("android.auto.grant.permissions")));
        capabilities.setCapability("newCommandTimeout", Integer.parseInt(config.getProperty("android.new.command.timeout")));
        
        capabilities.setCapability("avd", config.getProperty("android.emulator.avd"));
        capabilities.setCapability("avdLaunchTimeout", 180000);
        capabilities.setCapability("avdReadyTimeout", 180000);
        
        return capabilities;
    }
    
    private static DesiredCapabilities getIOSCapabilities() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        
        capabilities.setCapability("platformName", config.getProperty("ios.platform.name"));
        capabilities.setCapability("platformVersion", config.getProperty("ios.platform.version"));
        capabilities.setCapability("deviceName", config.getProperty("ios.device.name"));
        capabilities.setCapability("automationName", config.getProperty("ios.automation.name"));
        capabilities.setCapability("app", config.getProperty("ios.app.path"));
        capabilities.setCapability("bundleId", config.getProperty("ios.bundle.id"));
        capabilities.setCapability("noReset", Boolean.parseBoolean(config.getProperty("ios.no.reset")));
        capabilities.setCapability("fullReset", Boolean.parseBoolean(config.getProperty("ios.full.reset")));
        capabilities.setCapability("autoAcceptAlerts", Boolean.parseBoolean(config.getProperty("ios.auto.accept.alerts")));
        capabilities.setCapability("newCommandTimeout", Integer.parseInt(config.getProperty("ios.new.command.timeout")));
        
        capabilities.setCapability("showXcodeLog", true);
        capabilities.setCapability("showIOSLog", true);
        
        return capabilities;
    }
    
    private static DesiredCapabilities getCapabilities(String platform) {
        switch (platform.toLowerCase()) {
            case "android":
                return getAndroidCapabilities();
            case "ios":
                return getIOSCapabilities();
            default:
                throw new IllegalArgumentException("Unsupported platform: " + platform);
        }
    }
    
    private static void loadConfiguration() throws IOException {
        if (config == null) {
            config = new Properties();
            String configPath = "src/main/resources/config.properties";
            try (FileInputStream fis = new FileInputStream(configPath)) {
                config.load(fis);
            } catch (IOException e) {
                logger.error("Failed to load configuration file: " + e.getMessage());
                throw e;
            }
        }
    }
    
    public static AppiumDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("Driver not initialized. Call initializeDriver() first.");
        }
        return driver;
    }
    
    public static void quitDriver() {
        if (driver != null) {
            try {
                driver.quit();
                driver = null;
                logger.info("Driver quit successfully");
            } catch (Exception e) {
                logger.error("Error quitting driver: " + e.getMessage(), e);
            }
        }
    }
    
    public static boolean isDriverInitialized() {
        return driver != null;
    }
    
    public static String getCurrentPlatform() {
        if (driver instanceof AndroidDriver) {
            return "android";
        } else if (driver instanceof IOSDriver) {
            return "ios";
        }
        return "unknown";
    }
}
