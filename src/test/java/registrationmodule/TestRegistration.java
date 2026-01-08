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
import java.util.List;

public class TestRegistration extends Baseclass_reg {

    @Test(priority = 1)
    public void testNavigationToSignIn() {
        driver.findElement(By.cssSelector("[data-test='nav-sign-in']")).click();
        WebElement loginHeader = driver.findElement(By.cssSelector("h3"));
        Assert.assertEquals(loginHeader.getText(), "Login", "Header text mismatch!");
    }

    @Test(priority = 2)
    public void testUserRegistration() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(By.cssSelector("[data-test='nav-sign-in']")).click();
        driver.findElement(By.cssSelector("[data-test='register-link']")).click();

        String Email = "harikalavoor444" + "@gmail.com";

        driver.findElement(By.id("first_name")).sendKeys("Steve");
        driver.findElement(By.id("last_name")).sendKeys("Harrington");

                driver.findElement(By.id("dob")).sendKeys("1995-05-20"); 

        driver.findElement(By.xpath("//input[@id='street']")).sendKeys("546 low lane");
        driver.findElement(By.xpath("//input[@id='postal_code']")).sendKeys("56001");
        driver.findElement(By.xpath("//input[@id='city']")).sendKeys("Hawkins");
        driver.findElement(By.xpath("//input[@id='state']")).sendKeys("Indiana");

        Select countrySelect = new Select(driver.findElement(By.xpath("//select[@id='country']")));
        countrySelect.selectByValue("US");

        driver.findElement(By.id("phone")).sendKeys("9876543210");
        driver.findElement(By.id("email")).sendKeys(Email);
        driver.findElement(By.id("password")).sendKeys("myPass1224!");

                WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", submitButton);

        try {
            wait.until(ExpectedConditions.urlContains("auth/login"));
            System.out.println("Registration successful! Redirected to login.");
        } catch (Exception e) {
                        System.out.println("Registration Failed. Checking for validation errors...");
            
                    List<WebElement> errors = driver.findElements(By.cssSelector(".alert, .invalid-feedback, .text-danger"));
            
            if (!errors.isEmpty()) {
                System.out.println("Validation Errors Found:");
                for (WebElement error : errors) {
                    if (error.isDisplayed()) {
                        System.out.println(" > " + error.getText());
                    }
                }
            } else {
                System.out.println("No error text found on page. Check screenshot.");
            }
            
            Assert.fail("Registration failed. URL remained: " + driver.getCurrentUrl());
        }
    }
    
    }
    	
   
