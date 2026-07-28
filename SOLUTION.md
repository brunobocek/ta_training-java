# Task 1: Pastebin Automation - Solution Guide

## Project Setup Complete ✓

### What Has Been Implemented

#### 1. **Project Configuration** ✓
- `pom.xml` with all required dependencies:
  - Selenium WebDriver 4.15.0
  - WebDriverManager 5.6.3
  - JUnit 4.13.2
  - Maven compiler and Surefire plugins

#### 2. **Driver Management** ✓
- **DriverSingleton.java** (Singleton Pattern)
  - Manages WebDriver lifecycle
  - Automatic ChromeDriver setup via WebDriverManager
  - Single instance throughout test execution
  - Clean teardown with `quitDriver()`

#### 3. **Page Object Model** ✓
- **PastebinHomePage.java** (Page Object)
  - Encapsulates all Pastebin interactions
  - Uses explicit WebDriverWait for stability
  - Methods:
    - `navigateTo()` - Navigate to Pastebin
    - `enterCode(String)` - Enter paste code
    - `enterPasteName(String)` - Set paste name
    - `selectExpiration(String)` - Select expiration time
    - `submitPaste()` - Submit the form
    - `getPasteUrl()` - Get created paste URL
    - `verifyPasteCode(String)` - Verify paste content
    - `createPaste(...)` - High-level method combining all steps

#### 4. **Test Implementation** ✓
- **CreatePasteTest.java** (JUnit Test)
  - Test class with @Before and @After lifecycle
  - `testCreateNewPaste()` method verifies:
    1. Navigation to Pastebin
    2. Paste creation with correct attributes
    3. Paste verification after creation
  - Assertions verify paste URL and content

### Project Structure
```
ta_training-java/
├── .git/
├── .idea/
├── .gitignore
├── pom.xml
├── README.md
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

### How to Run the Tests

#### Prerequisites
- Java 11+
- Maven 3.6+
- Chrome browser installed
- Internet connection

#### Build and Test
```bash
# Navigate to project directory
cd ta_training-java

# Install dependencies and build
mvn clean install

# Run all tests
mvn test

# Run specific test
mvn test -Dtest=CreatePasteTest

# Run test with detailed output
mvn test -X
```

#### Expected Output
```
Running com.epam.training.bruno_bocek.webdriver.task1.tests.CreatePasteTest
Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: X.XXX s
```

### Test Execution Flow

1. **@Before Setup**
   - Gets WebDriver instance from DriverSingleton
   - Initializes PastebinHomePage object

2. **Test Execution**
   - Navigates to https://pastebin.com/
   - Enters code: "Hello from WebDriver"
   - Enters name: "helloweb"
   - Selects expiration: "10 Minutes" (10M)
   - Submits form

3. **Verification**
   - Confirms paste was created (URL check)
   - Verifies paste content is visible

4. **@After Teardown**
   - Closes WebDriver
   - Cleans up resources

### Best Practices Implemented

✓ **Page Object Model** - Encapsulation and maintainability
✓ **Singleton Pattern** - Single WebDriver instance
✓ **Explicit Waits** - Prevents flaky tests
✓ **ExpectedConditions** - Robust element waiting
✓ **JUnit Lifecycle** - Proper setup/teardown
✓ **Clear Naming** - Self-documenting methods
✓ **Documentation** - JavaDoc comments
✓ **Separation of Concerns** - Driver, Pages, Tests
✓ **Test Data Constants** - Easy to modify
✓ **Meaningful Assertions** - Clear test validation

### Stability Measures

- Uses WebDriverWait with 10-second timeout
- Waits for elements to be visible before interaction
- Waits for elements to be clickable before clicking
- Handles dynamic page loading
- No implicit waits (uses explicit only)
- Proper exception handling

### Troubleshooting

**Issue:** ChromeDriver download fails
- **Solution:** Ensure internet connection, WebDriverManager will auto-download

**Issue:** Test timeout
- **Solution:** Increase TIMEOUT in PastebinHomePage.java if network is slow

**Issue:** Element not found
- **Solution:** Pastebin HTML may have changed, update selectors in PastebinHomePage.java

### Files Summary

| File | Purpose | Size |
|------|---------|------|
| pom.xml | Maven configuration & dependencies | 2KB |
| DriverSingleton.java | WebDriver lifecycle management | 1KB |
| PastebinHomePage.java | Page object for Pastebin | 4KB |
| CreatePasteTest.java | JUnit test class | 2KB |
| README.md | Project documentation | 3KB |
| .gitignore | Git ignore rules | 0.2KB |

### Next Steps

To enhance the solution, consider:
1. Adding multiple test scenarios
2. Implementing screenshot capture on failure
3. Adding test logging
4. Parameterizing test data
5. Adding more detailed assertions
6. Implementing retry logic for flaky elements

---
**Ready to Execute:** The project is fully configured and ready to run. Use `mvn test` to execute the automation test.
