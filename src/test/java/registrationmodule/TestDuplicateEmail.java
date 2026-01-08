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

public class TestDuplicateEmail extends Baseclass_reg {

    @Test
    public void testDuplicateEmailRegistration() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                driver.findElement(By.cssSelector("[data-test='nav-sign-in']")).click();
        driver.findElement(By.cssSelector("[data-test='register-link']")).click();

                driver.findElement(By.id("first_name")).sendKeys("Steve");
        driver.findElement(By.id("last_name")).sendKeys("Harrington");
        driver.findElement(By.id("dob")).sendKeys("1995-05-20");
        driver.findElement(By.id("street")).sendKeys("546 Low Lane");
        driver.findElement(By.id("postal_code")).sendKeys("56001");
        driver.findElement(By.id("city")).sendKeys("Hawkins");
        driver.findElement(By.id("state")).sendKeys("Indiana");

        Select countrySelect = new Select(driver.findElement(By.id("country")));
        countrySelect.selectByValue("US");

        driver.findElement(By.id("phone")).sendKeys("9876543210");

                        driver.findElement(By.id("email")).sendKeys("harikalavoor444@gmail.com");

        driver.findElement(By.id("password")).sendKeys("Unique!Pass2025");

                WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", submitButton);

                try {
                        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert, .invalid-feedback, .text-danger")
            ));

            String message = error.getText().toLowerCase();
            System.out.println("Validation Message Found: " + message);

                        boolean isDuplicateError = message.contains("exists") || 
                                       message.contains("already") || 
                                       message.contains("taken") ||
                                       message.contains("use");
                                       
            Assert.assertTrue(isDuplicateError, "The error message did not mention the email is already registered.");
            
                        Assert.assertTrue(driver.getCurrentUrl().contains("register"), 
                "Error: The system allowed registration with a duplicate email!");

        } catch (Exception e) {
            Assert.fail("Test Failed: No error message appeared when using an already registered email.");
        }
    }
}