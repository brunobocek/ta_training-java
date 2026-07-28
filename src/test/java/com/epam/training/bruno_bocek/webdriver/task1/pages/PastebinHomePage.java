package com.epam.training.bruno_bocek.webdriver.task1.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Model for Pastebin Homepage.
 * Encapsulates all interactions with the Pastebin create paste page.
 */
public class PastebinHomePage {
    private static final String BASE_URL = "https://pastebin.com/";
    private static final int TIMEOUT = 10;

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By codeTextArea = By.id("postform-text");
    private By pasteNameInput = By.id("postform-name");
    private By expirationDropdown = By.id("postform-expiration");
    private By submitButton = By.cssSelector("button[type='submit']");
    private By successUrl = By.cssSelector("div.row h1");

    public PastebinHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
    }

    /**
     * Navigates to the Pastebin homepage.
     */
    public void navigateTo() {
        driver.navigate().to(BASE_URL);
        // Wait for the page to load
        wait.until(ExpectedConditions.presenceOfElementLocated(codeTextArea));
    }

    /**
     * Enters code into the paste code area.
     *
     * @param code The code to paste
     */
    public void enterCode(String code) {
        WebElement codeField = wait.until(ExpectedConditions.visibilityOfElementLocated(codeTextArea));
        codeField.clear();
        codeField.sendKeys(code);
    }

    /**
     * Enters the paste name/title.
     *
     * @param name The name of the paste
     */
    public void enterPasteName(String name) {
        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(pasteNameInput));
        nameField.clear();
        nameField.sendKeys(name);
    }

    /**
     * Selects the paste expiration time.
     *
     * @param expirationTime The expiration time (e.g., "10M" for 10 minutes)
     */
    public void selectExpiration(String expirationTime) {
        WebElement expirationSelect = wait.until(ExpectedConditions.presenceOfElementLocated(expirationDropdown));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(expirationSelect));
            Select select = new Select(expirationSelect);
            select.selectByValue(expirationTime);
        } catch (Exception e) {
            // Fallback to JS if normal selection fails (invisible/overlay issues)
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('change'));",
                    expirationSelect, expirationTime);
        }
    }

    /**
     * Submits the paste form.
     */
    public void submitPaste() {
        WebElement submit = null;
        try {
            submit = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
            submit.click();
        } catch (Exception e) {
            // Fallback to JS click in case of overlays or invisible button issues
            if (submit == null) {
                submit = driver.findElement(submitButton);
            }
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
        }
    }

    /**
     * Waits for the paste to be created and returns the new paste URL.
     *
     * @return The URL of the created paste
     */
    public String getPasteUrl() {
        // Wait for navigation away from the homepage (paste creation redirects to a new URL)
        wait.until(d -> !d.getCurrentUrl().equals(BASE_URL));
        String url = driver.getCurrentUrl();
        System.out.println("[TEST] Paste URL: " + url);
        return url;
    }

    /**
     * Verifies the created paste contains the expected code.
     *
     * @param expectedCode The code to verify
     * @return true if the code is present on the page
     */
    public boolean verifyPasteCode(String expectedCode) {
        try {
            // Wait until the page source contains expected code (more robust than text node search for dynamic renderers)
            wait.until(d -> d.getPageSource().contains(expectedCode));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Creates a new paste with the specified attributes.
     *
     * @param code            The code to paste
     * @param pasteName       The name of the paste
     * @param expirationTime  The expiration time (e.g., "10M" for 10 minutes)
     */
    public void createPaste(String code, String pasteName, String expirationTime) {
        navigateTo();
        enterCode(code);
        enterPasteName(pasteName);
        selectExpiration(expirationTime);
        submitPaste();
    }
}
