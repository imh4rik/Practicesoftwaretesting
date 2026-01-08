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

public class TestNonEnglishCharacters extends Baseclass_reg {

    @Test
    public void testNonEnglishNameRegistration() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                driver.findElement(By.cssSelector("[data-test='nav-sign-in']")).click();
        driver.findElement(By.cssSelector("[data-test='register-link']")).click();

                                driver.findElement(By.id("first_name")).sendKeys("हरि");
        driver.findElement(By.id("last_name")).sendKeys("García");
        
        driver.findElement(By.id("dob")).sendKeys("1992-10-10");
        driver.findElement(By.id("street")).sendKeys("Calle de Alcalá 1");
        driver.findElement(By.id("postal_code")).sendKeys("28014");
        driver.findElement(By.id("city")).sendKeys("Madrid");
        driver.findElement(By.id("state")).sendKeys("Madrid");

        Select countrySelect = new Select(driver.findElement(By.id("country")));
        countrySelect.selectByValue("ES"); 
        driver.findElement(By.id("phone")).sendKeys("6123456787");
        
        String uniqueEmail = "harik1224"+"@gmail.com";
        driver.findElement(By.id("email")).sendKeys(uniqueEmail);

                driver.findElement(By.id("password")).sendKeys("Abac@12245"); 

                WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", submitButton);

                try {
                        wait.until(ExpectedConditions.urlContains("auth/login"));
            System.out.println("Registration successful with non-English characters!");
            
        } catch (Exception e) {
                        System.out.println("Registration failed or error appeared. Checking for validation messages...");
            
            WebElement error = driver.findElement(By.cssSelector(".alert, .invalid-feedback, .text-danger"));
            if (error.isDisplayed()) {
                System.out.println("Validation Error Found: " + error.getText());
                Assert.fail("The application does not support non-English characters in names: " + error.getText());
            } else {
                Assert.fail("System failed to register non-English name and showed no error.");
            }
        }
    }
}