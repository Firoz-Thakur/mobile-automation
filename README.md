# Mobile Automation Framework - Sauce Labs Swag App

A comprehensive mobile automation testing framework for the Sauce Labs Swag mobile application, built with Java, Appium, and Maven.

## 🎯 Project Overview

This framework demonstrates real-world mobile automation skills including:
- **UI Flow Coverage**: Complete automation of login, product catalog, cart, checkout, and logout flows
- **Locator Strategy & Waits**: Robust element identification and synchronization strategies
- **Code Structure & Maintainability**: Page Object Model with clean, scalable architecture
- **Edge Case Test Coverage**: Comprehensive negative testing and error scenarios
- **Cross-Platform Support**: Android and iOS automation capabilities

## 🏗️ Architecture

### Framework Components
- **Page Objects**: Encapsulated UI interactions for each app screen
- **Driver Management**: Cross-platform Appium driver initialization and management
- **Test Classes**: Organized test scenarios by functionality
- **Configuration Management**: Environment-specific settings and test data
- **Reporting & Logging**: Comprehensive test execution logging and screenshots

### Page Objects
- `LoginPage`: Login functionality and validation
- `ProductsPage`: Product catalog, sorting, and cart management
- `CartPage`: Cart viewing and item management
- `CheckoutPage`: Checkout flow and form validation
- `ProductDetailPage`: Product detail viewing
- `MenuPage`: Menu navigation and logout

## 🚀 Prerequisites

### Required Software
- **Java 8 or higher**
- **Maven 3.6+**
- **Appium Server 2.0+**
- **Android SDK** (for Android testing)
- **Xcode** (for iOS testing, macOS only)

### Device/Emulator Setup
- **Android**: Emulator or physical device with API level 21+
- **iOS**: Simulator (macOS) or physical device with iOS 12+

### App Installation
Download the Sauce Labs Swag app:
- **Android**: `sauce-demo.apk` from [Sauce Labs releases](https://github.com/saucelabs/sample-app-mobile/releases)
- **iOS**: `sauce-demo.ipa` from [Sauce Labs releases](https://github.com/saucelabs/sample-app-mobile/releases)

## 📋 Setup Instructions

### 1. Clone the Repository
```bash
git clone <repository-url>
cd mobile-automation-project
```

### 2. Install Dependencies
```bash
mvn clean install
```

### 3. Configure Appium Server
Start Appium server with default settings:
```bash
appium
```

### 4. Configure Device/Emulator
- **Android**: Start Android emulator or connect physical device
- **iOS**: Start iOS simulator (macOS) or connect physical device

### 5. Update Configuration
Edit `src/main/resources/config.properties`:
```properties
# Update paths to match your environment
android.app.path=./apps/sauce-demo.apk
ios.app.path=./apps/sauce-demo.ipa

# Update device/emulator settings
android.device.name=Your_Device_Name
ios.device.name=Your_Device_Name
```

## 🧪 Test Execution

### Run All Tests
```bash
# Android tests
mvn test -P android

# iOS tests
mvn test -P ios

# All platforms
mvn test
```

### Run Specific Test Classes
```bash
# Login tests only
mvn test -Dtest=LoginTest

# Product tests only
mvn test -Dtest=ProductTest

# Integration tests only
mvn test -Dtest=IntegrationTest
```

### Run with Custom Parameters
```bash
mvn test -Dplatform=android -Ddevice=emulator
mvn test -Dplatform=ios -Ddevice=simulator
```

## 📱 Test Scenarios

### 1. Login Tests
- ✅ Valid user login
- ❌ Invalid credentials
- ❌ Locked out user
- ❌ Empty fields validation

### 2. Product Tests
- ✅ Product catalog display
- ✅ Product sorting (name, price)
- ✅ Product detail viewing
- ✅ Add/remove from cart

### 3. Cart Tests
- ✅ View cart contents
- ✅ Add/remove items
- ✅ Cart count validation
- ✅ Continue shopping flow

### 4. Checkout Tests
- ✅ Successful checkout flow
- ✅ Form validation
- ✅ Empty cart handling
- ✅ Cancel checkout

### 5. Logout Tests
- ✅ Successful logout
- ✅ Return to login screen
- ✅ Cart clearing on logout

### 6. Integration Tests
- ✅ Complete user journey
- ✅ Product sorting and selection
- ✅ Cart management flow
- ✅ Negative scenarios

## 🔧 Configuration

### Test Data
Test data is configured in `src/main/resources/testdata.json`:
```json
{
  "users": {
    "standard_user": {"username": "standard_user", "password": "secret_sauce"},
    "locked_out_user": {"username": "locked_out_user", "password": "secret_sauce"},
    "problem_user": {"username": "problem_user", "password": "secret_sauce"}
  },
  "test_data": {
    "checkout": {
      "valid_user": {"firstName": "John", "lastName": "Doe", "postalCode": "12345"}
    }
  }
}
```

### Platform-Specific Settings
- **Android**: UiAutomator2 automation, APK installation
- **iOS**: XCUITest automation, IPA installation
- **Cross-platform**: Shared locators and test logic

## 📊 Reporting & Logging

### Screenshots
- Automatic screenshots on test failures
- Stored in `./screenshots/` directory
- Timestamped filenames for easy identification

### Logs
- Comprehensive logging with Log4j2
- Test execution details and debugging information
- Stored in `./logs/automation.log`

### Test Results
- Test execution status and timing
- Pass/fail results with detailed error messages
- Integration with CI/CD pipelines

## 🚨 Troubleshooting

### Common Issues

#### Appium Connection
```bash
# Check Appium server status
curl http://localhost:4723/status

# Restart Appium server
appium --base-path /wd/hub
```

#### Device Connection
```bash
# Android devices
adb devices

# iOS devices (macOS)
xcrun simctl list devices
```

#### App Installation
```bash
# Android
adb install -r sauce-demo.apk

# iOS (requires Xcode)
# Use Xcode to install IPA on simulator
```

### Debug Mode
Enable debug logging in `config.properties`:
```properties
logging.level=DEBUG
```

## 🏆 Features

### ✅ Implemented
- **Complete UI Flow Coverage**: All major app flows automated
- **Robust Locator Strategy**: Cross-platform element identification
- **Comprehensive Wait Strategies**: Smart synchronization mechanisms
- **Extensive Edge Case Testing**: Negative scenarios and error handling
- **Cross-Platform Support**: Android and iOS automation
- **Page Object Model**: Maintainable and scalable architecture
- **Test Data Management**: Externalized test configuration
- **Screenshot Capture**: Automatic failure documentation
- **Detailed Logging**: Comprehensive execution tracking

### 🔮 Future Enhancements
- **API Validation**: Intercept and validate network requests
- **Performance Testing**: Response time and resource usage metrics
- **Visual Testing**: Image comparison and UI validation
- **Parallel Execution**: Multi-device test execution
- **Cloud Integration**: Sauce Labs, BrowserStack integration

## 📁 Project Structure

```
mobile-automation-project/
├── src/
│   ├── main/java/com/mobileautomation/
│   │   ├── config/           # Configuration management
│   │   ├── drivers/          # Driver initialization
│   │   ├── pages/            # Page objects
│   │   ├── test/             # Test classes
│   │   └── utils/            # Utility classes
│   └── resources/
│       ├── config.properties # Appium configuration
│       └── testdata.json     # Test data
├── tests/                     # Additional test resources
├── screenshots/               # Test failure screenshots
├── reports/                   # Test execution reports
├── pom.xml                    # Maven configuration
└── README.md                  # This file
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Implement your changes
4. Add appropriate tests
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🙏 Acknowledgments

- **Sauce Labs** for providing the test application
- **Appium** community for the excellent automation framework
- **TestNG** for robust test execution capabilities

## 📞 Support

For questions or issues:
1. Check the troubleshooting section
2. Review the logs and screenshots
3. Create an issue in the repository
4. Contact the development team

---

**Happy Testing! 🚀**
