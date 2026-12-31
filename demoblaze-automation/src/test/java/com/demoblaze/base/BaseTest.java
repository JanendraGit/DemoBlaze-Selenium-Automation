package com.demoblaze.base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

// Every test class extends this class.
// It opens a new browser before each test and closes it after each test.
public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1366,900");

        // Run without a visible window: mvn test -Dheadless=true
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }

        driver = new ChromeDriver(options);
        driver.get("https://www.demoblaze.com/");
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(ITestResult result) {
        if (driver != null && result.getStatus() == ITestResult.FAILURE) {
            saveScreenshot(result.getName());
        }
        if (driver != null) {
            driver.quit();
        }
    }

    // Saves a picture of the page when a test fails
    private void saveScreenshot(String testName) {
        try {
            File picture = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.createDirectories(Path.of("target", "screenshots"));
            Files.copy(picture.toPath(), Path.of("target", "screenshots", testName + ".png"),
                    StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            System.out.println("Could not save screenshot: " + e.getMessage());
        }
    }
}
