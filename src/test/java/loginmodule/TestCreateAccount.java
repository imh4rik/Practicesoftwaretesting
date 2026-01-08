package loginmodule;

import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestCreateAccount extends Baseclass_log {

    @Test
    public void createNewUserAccount() {
        // 1. Setup Wait and Navigate
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().to("https://practicesoftwaretesting.com/auth/register");
        
        System.out.println("Navigating to Registration Page...");

        // 2. Fill in Registration Details
        driver.findElement(By.id("first_name")).sendKeys("Hari");
        driver.findElement(By.id("last_name")).sendKeys("Tester");
        driver.findElement(By.id("dob")).sendKeys("1995-01-01");
        driver.findElement(By.id("street")).sendKeys("123 Automation Lane");
        driver.findElement(By.id("postal_code")).sendKeys("67890");
        driver.findElement(By.id("city")).sendKeys("Tech City");
        driver.findElement(By.id("state")).sendKeys("Testing State");

        // Handle Country Dropdown
        Select country = new Select(driver.findElement(By.id("country")));
        country.selectByValue("US");

        driver.findElement(By.id("phone")).sendKeys("9876543210");
        
        // Use the email you provided (or a unique one if this is already taken)
        String emailToRegister = "harikalavoor444@gmail.com";
        driver.findElement(By.id("email")).sendKeys(emailToRegister);
        
        // Using the password from your login script
        driver.findElement(By.id("password")).sendKeys("myPass1224!");

        // 3. Click Register Button
        WebElement registerBtn = driver.findElement(By.cssSelector("button[type='submit']"));
        
        // Using JavascriptExecutor to ensure the click happens even if covered by a footer
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", registerBtn);

        // 4. Verification Logic
        try {
            // After successful registration, the site usually redirects to the Login page
            wait.until(ExpectedConditions.urlContains("login"));
            
            WebElement loginHeader = driver.findElement(By.tagName("h3"));
            String headerText = loginHeader.getText();
            
            System.out.println("Success! Redirected to: " + headerText);
            Assert.assertEquals(headerText, "Login", "Registration failed: Did not redirect to Login page.");

        } catch (Exception e) {
            // Check for validation errors if the URL didn't change
            List<WebElement> errors = driver.findElements(By.cssSelector(".alert, .invalid-feedback"));
            
            if (!errors.isEmpty()) {
                String errorText = errors.get(0).getText();
                System.out.println("Registration Failed: " + errorText);
                Assert.fail("Account creation failed due to: " + errorText);
            } else {
                Assert.fail("Test failed: Timed out waiting for registration redirect.");
            }
        }
    }
}