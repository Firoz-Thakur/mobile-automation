package com.mobileautomation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public final class AppDownloader {

    private static final Logger logger = LogManager.getLogger(AppDownloader.class);

    private AppDownloader() {}

    public static String ensureAppPresent(String platform, Properties config) {
        String appPathProp = platform.equalsIgnoreCase("android")
                ? config.getProperty("android.app.path", "./apps/sauce-demo.apk")
                : config.getProperty("ios.app.path", "./apps/sauce-demo.ipa");

        Path appPath = Paths.get(appPathProp).toAbsolutePath().normalize();
        if (Files.exists(appPath)) {
            logger.info("App found: " + appPath);
            return appPath.toString();
        }

        String downloadUrl = platform.equalsIgnoreCase("android")
                ? config.getProperty("android.app.download.url")
                : config.getProperty("ios.app.download.url");

        if (downloadUrl == null || downloadUrl.trim().isEmpty()) {
            throw new IllegalStateException("App binary not found at " + appPath + ". Set a valid path or provide '" +
                    (platform.equalsIgnoreCase("android") ? "android.app.download.url" : "ios.app.download.url") + "' in config.properties.");
        }

        try {
            Path appsDir = appPath.getParent();
            if (appsDir != null && !Files.exists(appsDir)) {
                Files.createDirectories(appsDir);
            }
            logger.info("Downloading app from: " + downloadUrl);
            try (InputStream in = new URL(downloadUrl).openStream()) {
                Files.copy(in, appPath);
            }
            logger.info("App downloaded to: " + appPath);
            return appPath.toString();
        } catch (IOException e) {
            throw new RuntimeException("Failed to download app from " + downloadUrl + ": " + e.getMessage(), e);
        }
    }
}


