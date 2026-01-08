package registrationmodule;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;


public class passwordmismatch extends Baseclass_reg {

    @Test(priority=1)
    public void testRegistrationEmptyFieldsValidation() throws InterruptedException {
        
        driver.findElement(By.linkText("Sign in")).click();

                driver.findElement(By.partialLinkText("Register your account")).click();

                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlContains("register"));

                WebElement registerBtn = driver.findElement(By.cssSelector("button[type='submit']"));
        registerBtn.click();

                        WebElement firstNameError = driver.findElement(By.cssSelector("#first_name + .invalid-feedback"));
        
                String actualError = firstNameError.getText();
        String expectedError = "First name is required.";
        
        System.out.println("Error found: " + actualError);
        Assert.assertEquals(actualError, expectedError, "First Name validation message did not match!");
    }

    @Test(priority=2)
    public void testPasswordMismatchValidation() throws InterruptedException {
           
                driver.findElement(By.linkText("Sign in")).click();
        driver.findElement(By.partialLinkText("Register your account")).click();

                driver.findElement(By.id("password")).sendKeys("Password123");

                driver.findElement(By.id("password_confirmation")).sendKeys("DifferentPass");

                driver.findElement(By.cssSelector("button[type='submit']")).click();

                WebElement passwordError = driver.findElement(By.cssSelector("#password_confirmation + .invalid-feedback"));
        
        String actualPassError = passwordError.getText();
        System.out.println("Password Error found: " + actualPassError);
        
                Assert.assertTrue(actualPassError.contains("match"), "Error message should mention 'match'");
    }
}