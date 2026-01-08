package loginmodule;

import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage extends Baseclass_log {
    
    @Test
    public void loginuser() {
        driver.navigate().to("https://practicesoftwaretesting.com/auth/login");
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                WebElement emailField = driver.findElement(By.id("email"));
        WebElement passwordField = driver.findElement(By.id("password"));
                        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Login']"))); 

                emailField.clear();
                emailField.sendKeys("harikalavoor444@gmail.com");
        
        passwordField.clear();
        passwordField.sendKeys("myPass1224!");
        
        loginBtn.click();

                try {
                        wait.until(ExpectedConditions.urlContains("account"));

                        WebElement pageHeader = driver.findElement(By.tagName("h1")); 
            String headerText = pageHeader.getText();

                        System.out.println("Current Page Header: " + headerText);

                        Assert.assertTrue(headerText.toLowerCase().contains("account"), 
                "Login failed: Header '" + headerText + "' did not contain 'account'");
            
            System.out.println("Login Test Passed: Successfully redirected to Account page.");

        } catch (Exception e) {
                        List<WebElement> errorMsg = driver.findElements(By.cssSelector(".help-block, .alert-danger"));
            if (!errorMsg.isEmpty()) {
                System.out.println("Login Failed with specific error: " + errorMsg.get(0).getText());
                Assert.fail("Login failed: " + errorMsg.get(0).getText());
            } else {
                System.out.println("Login Failed. Timed out waiting for redirection.");
                System.out.println("Current URL: " + driver.getCurrentUrl());
                Assert.fail("Test failed due to timeout. Check internet or element locators.");
            }
        }
    }
}