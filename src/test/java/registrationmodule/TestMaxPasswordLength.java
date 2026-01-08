package registrationmodule;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestMaxPasswordLength extends Baseclass_reg {

    @Test
    public void testPasswordExceedingMaximumLimit() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Navigation
        driver.findElement(By.cssSelector("[data-test='nav-sign-in']")).click();
        driver.findElement(By.cssSelector("[data-test='register-link']")).click();

        // 2. Fill standard fields
        driver.findElement(By.id("first_name")).sendKeys("Max");
        driver.findElement(By.id("last_name")).sendKeys("Tester");
        driver.findElement(By.id("dob")).sendKeys("1990-01-01");
        driver.findElement(By.id("street")).sendKeys("999 Limit Road");
        driver.findElement(By.id("postal_code")).sendKeys("56001");
        driver.findElement(By.id("city")).sendKeys("Hawkins");
        driver.findElement(By.id("state")).sendKeys("Indiana");

        Select countrySelect = new Select(driver.findElement(By.id("country")));
        countrySelect.selectByValue("US");

        driver.findElement(By.id("phone")).sendKeys("9876543210");
        driver.findElement(By.id("email")).sendKeys("max_" + System.currentTimeMillis() + "@gmail.com");

        // 3. Check for 'maxlength' attribute before typing
        WebElement passwordField = driver.findElement(By.id("password"));
        String maxLength = passwordField.getAttribute("maxlength");

        // 4. Try to type a very long complex password
        String longPassword = "Abc@123".repeat(30); // 210 characters
        passwordField.sendKeys(longPassword);

        // 5. Submit
        WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", submitButton);

        // 6. Verification Logic
        try {
            // Wait for error message
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert, .invalid-feedback, .text-danger")
            ));

            System.out.println("Validation Message Found: " + error.getText());
            Assert.assertTrue(driver.getCurrentUrl().contains("register"), "Site allowed too many characters!");

        } catch (Exception e) {
            // If no error message, let's see if the browser blocked the input
            if (maxLength != null && !maxLength.equals("-1")) {
                System.out.println("Test Passed: The browser has a 'maxlength' of " + maxLength + ". No error message needed because the browser blocks extra typing.");
            } else if (driver.getCurrentUrl().contains("auth/login")) {
                Assert.fail("Test Failed: The system accepted a 210-character password and redirected to login! This is a security risk.");
            } else {
                Assert.fail("Test Failed: No error message appeared and we didn't redirect. Unknown state.");
            }
        }
    }
}