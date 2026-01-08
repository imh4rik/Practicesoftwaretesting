package loginmodule;

import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginWithSpaces extends Baseclass_log {

    @Test
    public void testEmailWithSpaces() {
                driver.navigate().to("https://practicesoftwaretesting.com/auth/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                WebElement emailField = driver.findElement(By.id("email"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Login']")));

                        String emailWithSpaces = "   harikalavoor444@gmail.com   ";
        
        emailField.clear();
        emailField.sendKeys(emailWithSpaces);
        
        passwordField.clear();
        passwordField.sendKeys("myPass1224!");

                loginBtn.click();

                try {
                        wait.until(ExpectedConditions.urlContains("account"));

            WebElement pageHeader = driver.findElement(By.tagName("h1")); 
            String headerText = pageHeader.getText();

            System.out.println("Login Success! The system trimmed the leading/trailing spaces.");
            Assert.assertTrue(headerText.toLowerCase().contains("account"), "Redirected to wrong page!");

        } catch (Exception e) {
                        List<WebElement> errors = driver.findElements(By.cssSelector(".help-block, .alert-danger"));
            
            if (!errors.isEmpty()) {
                String errorMsg = errors.get(0).getText();
                System.out.println("Login Failed with spaces. Error: " + errorMsg);
                Assert.fail("The system did not trim the spaces and denied login: " + errorMsg);
            } else {
                Assert.fail("Test failed due to timeout. The system likely got stuck on the login page.");
            }
        }
    }
}