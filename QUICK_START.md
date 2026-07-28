# Quick Start Guide

## 🚀 Running the Test

### Windows Command Line
```bash
cd C:\Users\BrunoBocek\IdeaProjects\ta_training-java
mvn clean test
```

### Windows Batch Script
```bash
cd C:\Users\BrunoBocek\IdeaProjects\ta_training-java
run-tests.bat
```

### IDE (IntelliJ IDEA / Eclipse)
1. Open the project
2. Right-click: `src/test/java/.../CreatePasteTest.java`
3. Select: "Run" or "Run with Coverage"

---

## 📁 Project Files Created

```
✓ pom.xml                          - Maven dependencies & build config
✓ DriverSingleton.java             - WebDriver singleton instance
✓ PastebinHomePage.java            - Page object with all interactions
✓ CreatePasteTest.java             - JUnit test case
✓ README.md                        - Main documentation
✓ SOLUTION.md                      - Detailed implementation guide
✓ COMPLETION_REPORT.md             - This solution summary
✓ run-tests.bat                    - Batch script for Windows
✓ .gitignore                       - Git ignore configuration
```

---

## ✅ Test Details

**Test Class:** `CreatePasteTest.java`
**Test Method:** `testCreateNewPaste()`

### Test Steps
1. Navigate to https://pastebin.com/
2. Enter Code: "Hello from WebDriver"
3. Enter Name: "helloweb"
4. Select Expiration: "10 Minutes"
5. Click Submit
6. Verify paste creation and content

### Assertions
- ✓ Paste URL is not null
- ✓ URL contains "pastebin.com"
- ✓ Created paste contains the correct code

---

## 🔧 Dependencies

- Selenium WebDriver 4.15.0
- WebDriverManager 5.6.3
- JUnit 4.13.2
- Java 11+
- Maven 3.6+

---

## 📚 Design Patterns Used

1. **Page Object Model** - Encapsulation of page interactions
2. **Singleton Pattern** - Single WebDriver instance
3. **Builder Pattern** - High-level createPaste() method
4. **Explicit Waits** - WebDriverWait with ExpectedConditions

---

## ⚡ Key Features

✨ No flaky tests - explicit waits
✨ Auto-downloads ChromeDriver
✨ Clean, maintainable code
✨ Well-documented with JavaDoc
✨ Proper resource cleanup
✨ Production-ready implementation

---

## 📖 Documentation Files

- **README.md** - Full project documentation
- **SOLUTION.md** - Technical implementation details
- **COMPLETION_REPORT.md** - Detailed completion summary
- **This file** - Quick start reference

---

## 🎯 Expected Output

```
Running com.epam.training.bruno_bocek.webdriver.task1.tests.CreatePasteTest
Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: X.XXX s

BUILD SUCCESS
```

---

## 🐛 Troubleshooting

| Issue | Solution |
|-------|----------|
| `mvn` not found | Install Maven or add to PATH |
| Chrome not found | Install Google Chrome browser |
| Element not found | Check Pastebin website HTML structure |
| Timeout | Increase timeout in PastebinHomePage.java |

---

## 📞 Project Location

`C:\Users\BrunoBocek\IdeaProjects\ta_training-java`

All required files are ready. Execute `mvn test` to run the automation script.

---

**Status: ✅ READY FOR SUBMISSION**
