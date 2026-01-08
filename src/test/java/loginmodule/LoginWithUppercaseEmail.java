package loginmodule;

import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginWithUppercaseEmail extends Baseclass_log {

    @Test
    public void testEmailCaseSensitivity() {
   
        driver.navigate().to("https://practicesoftwaretesting.com/auth/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                WebElement emailField = driver.findElement(By.id("email"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Login']")));

                        String uppercaseEmail = "HARIKALAVOOR444@GMAIL.COM";
        
        emailField.clear();
        emailField.sendKeys(uppercaseEmail);
        
        passwordField.clear();
        passwordField.sendKeys("myPass1224!");

                loginBtn.click();

                try {
                        wait.until(ExpectedConditions.urlContains("account"));

            WebElement pageHeader = driver.findElement(By.tagName("h1")); 
            String headerText = pageHeader.getText();

            System.out.println("Login Success with Uppercase Email. Header: " + headerText);

                        Assert.assertTrue(headerText.toLowerCase().contains("account"), 
                "Login failed using Uppercase email: System might be case-sensitive!");

        } catch (Exception e) {
                        List<WebElement> errors = driver.findElements(By.cssSelector(".help-block, .alert-danger"));
            
            if (!errors.isEmpty()) {
                String errorMsg = errors.get(0).getText();
                System.out.println("Login Failed. Error message: " + errorMsg);
                Assert.fail("The system treated the email as case-sensitive and denied login: " + errorMsg);
            } else {
                Assert.fail("Test failed due to timeout or navigation error. Current URL: " + driver.getCurrentUrl());
            }
        }
    }
}