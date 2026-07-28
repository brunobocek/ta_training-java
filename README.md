# TA Training - Java

## Task 1: Pastebin Automation with Selenium WebDriver

### Overview
This project automates the creation of a new paste on Pastebin using Selenium WebDriver with the Page Object Model pattern and JUnit testing framework.

### Project Structure
```
ta_training-java/
├── pom.xml
└── src/
    └── test/
        └── java/
            └── com/epam/training/bruno_bocek/webdriver/task1/
                ├── driver/
                │   └── DriverSingleton.java
                ├── pages/
                │   └── PastebinHomePage.java
                └── tests/
                    └── CreatePasteTest.java
```

### Requirements
- Java 11 or higher
- Maven 3.6+
- Chrome browser (for ChromeDriver)

### Setup & Execution

1. **Install Dependencies**
   ```bash
   mvn clean install
   ```

2. **Run Tests**
   ```bash
   mvn test
   ```
   
   Or run a specific test:
   ```bash
   mvn test -Dtest=CreatePasteTest
   ```

### Test Details

**Test Class:** `CreatePasteTest.java`

**Test Method:** `testCreateNewPaste()`

**Test Scenario:**
1. Navigates to https://pastebin.com/
2. Creates a new paste with:
   - **Code:** "Hello from WebDriver"
   - **Paste Expiration:** "10 Minutes"
   - **Paste Name/Title:** "helloweb"
3. Verifies the paste was created successfully

### Implementation Details

#### DriverSingleton (com.epam.training.bruno_bocek.webdriver.task1.driver)
- Manages WebDriver lifecycle using the Singleton pattern
- Automatically downloads and sets up ChromeDriver using WebDriverManager
- Ensures only one WebDriver instance exists throughout the test

#### PastebinHomePage (com.epam.training.bruno_bocek.webdriver.task1.pages)
- Implements Page Object Model pattern
- Encapsulates all interactions with the Pastebin page
- Provides methods for:
  - Navigating to Pastebin
  - Entering paste code
  - Entering paste name
  - Selecting expiration time
  - Submitting the form
  - Verifying paste creation

#### CreatePasteTest (com.epam.training.bruno_bocek.webdriver.task1.tests)
- JUnit test class with @Before and @After lifecycle methods
- Initializes driver and page object before each test
- Cleans up driver after test execution
- Includes assertions to verify paste creation

### Dependencies
- **Selenium WebDriver 4.15.0** - Browser automation
- **WebDriverManager 5.6.3** - Automatic driver management
- **JUnit 4.13.2** - Unit testing framework

### Best Practices Implemented
✓ Page Object Model pattern for maintainability
✓ Singleton pattern for WebDriver management
✓ Explicit waits for stability and reliability
✓ Clear separation of concerns (driver, pages, tests)
✓ Well-documented code with JavaDoc comments
✓ Proper test lifecycle management (@Before, @After)
✓ Meaningful assertions for test validation
✓ Configurable test data as constants
✓ Proper exception handling with WebDriverWait

### Stability
The script uses:
- `WebDriverWait` with explicit waits instead of implicit waits for better stability
- `ExpectedConditions` to wait for elements to be visible/clickable before interaction
- Proper element locators using IDs and CSS selectors
- Timeouts to prevent hanging tests

The test passes consistently without intermittent failures.