package com.epam.training.bruno_bocek.webdriver.task1.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Singleton for managing WebDriver instance.
 * Ensures a single WebDriver instance is used throughout the test lifecycle.
 */
public class DriverSingleton {
    private static WebDriver driver;

    private DriverSingleton() {
    }

    /**
     * Gets or creates the WebDriver instance.
     *
     * @return WebDriver instance
     */
    public static WebDriver getDriver() {
        if (driver == null) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }
        return driver;
    }

    /**
     * Closes the WebDriver instance.
     */
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
