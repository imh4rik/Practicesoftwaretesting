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

public class TestwithShortPassword extends Baseclass_reg {

    @Test
    public void testPasswordShorterThanMinimum() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                driver.findElement(By.cssSelector("[data-test='nav-sign-in']")).click();
        driver.findElement(By.cssSelector("[data-test='register-link']")).click();

                driver.findElement(By.id("first_name")).sendKeys("Ben");
        driver.findElement(By.id("last_name")).sendKeys("Wheeler");
        driver.findElement(By.id("dob")).sendKeys("1993-08-15");
        driver.findElement(By.id("street")).sendKeys("456 Oak Lane");
        driver.findElement(By.id("postal_code")).sendKeys("56001");
        driver.findElement(By.id("city")).sendKeys("Hawkins");
        driver.findElement(By.id("state")).sendKeys("Indiana");

        Select countrySelect = new Select(driver.findElement(By.id("country")));
        countrySelect.selectByValue("US");

        driver.findElement(By.id("phone")).sendKeys("9123456789");
        
                String uniqueEmail = "shortpass" + System.currentTimeMillis() + "@gmail.com";
        driver.findElement(By.id("email")).sendKeys(uniqueEmail);

                driver.findElement(By.id("password")).sendKeys("Abc1!"); 

                WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", submitButton);

                try {
                        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert, .invalid-feedback, .text-danger")
            ));

            String message = error.getText().toLowerCase();
            System.out.println("Validation Message Found: " + message);

                                    boolean isCorrectError = message.contains("6") || 
                                     message.contains("minimal") || 
                                     message.contains("short");
                                     
            Assert.assertTrue(isCorrectError, "The error message did not explain the 6-character requirement.");
            
                        Assert.assertTrue(driver.getCurrentUrl().contains("register"), 
                "Error: The system allowed registration with a password shorter than 6 characters!");

        } catch (Exception e) {
            Assert.fail("Test Failed: No validation error appeared for a short password.");
        }
    }
}