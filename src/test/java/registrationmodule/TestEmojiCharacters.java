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

public class TestEmojiCharacters extends Baseclass_reg {

    @Test
    public void testEmojiInNameRegistration() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                driver.findElement(By.cssSelector("[data-test='nav-sign-in']")).click();
        driver.findElement(By.cssSelector("[data-test='register-link']")).click();

                                driver.findElement(By.id("first_name")).sendKeys("Steve ");
        driver.findElement(By.id("last_name")).sendKeys("Harrington ✨");
        
        driver.findElement(By.id("dob")).sendKeys("1995-05-20");
        driver.findElement(By.id("street")).sendKeys("546 Low Lane");
        driver.findElement(By.id("postal_code")).sendKeys("56001");
        driver.findElement(By.id("city")).sendKeys("Hawkins");
        driver.findElement(By.id("state")).sendKeys("Indiana");

        Select countrySelect = new Select(driver.findElement(By.id("country")));
        countrySelect.selectByValue("US");

        driver.findElement(By.id("phone")).sendKeys("9876543210");
        
        String uniqueEmail = "emoji_test" + System.currentTimeMillis() + "@gmail.com";
        driver.findElement(By.id("email")).sendKeys(uniqueEmail);

                driver.findElement(By.id("password")).sendKeys("Unique!Pass#2025"); 

                WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", submitButton);

                try {
                        wait.until(ExpectedConditions.urlContains("auth/login"));
            System.out.println("Registration successful! The system supports Emojis in name fields.");
            
        } catch (Exception e) {
                        WebElement error = driver.findElement(By.cssSelector(".alert, .invalid-feedback, .text-danger"));
            String errorMsg = error.getText();
            System.out.println("Registration failed. Error: " + errorMsg);
            
            Assert.fail("The application does not support Emojis or symbols in name fields.");
        }
    }
}