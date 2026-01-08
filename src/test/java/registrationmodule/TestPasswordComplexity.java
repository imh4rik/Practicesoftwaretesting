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

public class TestPasswordComplexity extends Baseclass_reg {

    @Test
    public void testPasswordMissingSpecialCharacter() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                driver.findElement(By.cssSelector("[data-test='nav-sign-in']")).click();
        driver.findElement(By.cssSelector("[data-test='register-link']")).click();

                driver.findElement(By.id("first_name")).sendKeys("Dustin");
        driver.findElement(By.id("last_name")).sendKeys("Henderson");
        driver.findElement(By.id("dob")).sendKeys("1995-05-20");
        driver.findElement(By.id("street")).sendKeys("123 Maple St");
        driver.findElement(By.id("postal_code")).sendKeys("56001");
        driver.findElement(By.id("city")).sendKeys("Hawkins");
        driver.findElement(By.id("state")).sendKeys("Indiana");

        Select countrySelect = new Select(driver.findElement(By.id("country")));
        countrySelect.selectByValue("US");

        driver.findElement(By.id("phone")).sendKeys("9876543210");
        
        String uniqueEmail = "complex_test" + System.currentTimeMillis() + "@gmail.com";
        driver.findElement(By.id("email")).sendKeys(uniqueEmail);

                        driver.findElement(By.id("password")).sendKeys("Abc12345"); 

                WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", submitButton);

                try {
                        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert, .invalid-feedback, .text-danger")
            ));

            String message = error.getText().toLowerCase();
            System.out.println("Validation Message Found: " + message);

                                    boolean isComplexityError = message.contains("character") || 
                                        message.contains("special") || 
                                        message.contains("invalid") ||
                                        message.contains("strong");
                                       
            Assert.assertTrue(isComplexityError, "The error message did not mention password complexity requirements.");
            
                        Assert.assertTrue(driver.getCurrentUrl().contains("register"), 
                "Error: The system allowed registration without a special character in the password!");

        } catch (Exception e) {
            Assert.fail("Test Failed: No validation error appeared for a password missing special characters.");
        }
    }
}