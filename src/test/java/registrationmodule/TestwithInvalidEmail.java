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

public class TestwithInvalidEmail extends Baseclass_reg {

    @Test
    public void testInvalidEmailFormat() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                driver.findElement(By.cssSelector("[data-test='nav-sign-in']")).click();
        driver.findElement(By.cssSelector("[data-test='register-link']")).click();

                driver.findElement(By.id("first_name")).sendKeys("Jane");
        driver.findElement(By.id("last_name")).sendKeys("Doe");
        driver.findElement(By.id("dob")).sendKeys("1998-05-15");
        driver.findElement(By.id("street")).sendKeys("789 Validation Ave");
        driver.findElement(By.id("postal_code")).sendKeys("12345");
        driver.findElement(By.id("city")).sendKeys("Chicago");
        driver.findElement(By.id("state")).sendKeys("Illinois");

        Select countrySelect = new Select(driver.findElement(By.id("country")));
        countrySelect.selectByValue("US");

        driver.findElement(By.id("phone")).sendKeys("1234567890");

                        driver.findElement(By.id("email")).sendKeys("janedoe");

        driver.findElement(By.id("password")).sendKeys("Uniquepassword@2025");

                WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", submitButton);

                try {
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert, .invalid-feedback, .text-danger")
            ));

            String message = error.getText().toLowerCase();
            System.out.println("Validation Message Found: " + message);

                        Assert.assertTrue(message.contains("email") || message.contains("format") || message.contains("invalid"), 
                "The error message did not mention email format issues.");
            
            Assert.assertTrue(driver.getCurrentUrl().contains("register"), 
                "Error: The system allowed registration with an invalid email format!");

        } catch (Exception e) {
                        String html5Message = driver.findElement(By.id("email")).getAttribute("validationMessage");
            
            if (html5Message != null && !html5Message.isEmpty()) {
                System.out.println("HTML5 Browser Validation detected: " + html5Message);
            } else {
                Assert.fail("Test Failed: No error message appeared for invalid email.");
            }
        }
    }
}