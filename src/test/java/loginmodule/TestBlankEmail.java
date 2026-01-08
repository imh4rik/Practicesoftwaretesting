package loginmodule;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestBlankEmail extends Baseclass_log {

    @Test
    public void testLoginWithEmptyEmail() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().to("https://practicesoftwaretesting.com/auth/login");

       
                driver.findElement(By.id("password")).sendKeys("myPass1224!");

                WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Login']"));
        loginBtn.click();

                try {
                                    WebElement emailError = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#email + .invalid-feedback, .alert-danger")
            ));

            String message = emailError.getText();
            System.out.println("Validation Message Found: " + message);

            Assert.assertTrue(message.toLowerCase().contains("required") || message.toLowerCase().contains("invalid"), 
                "Expected a 'required' message, but found: " + message);
            
            Assert.assertTrue(driver.getCurrentUrl().contains("login"), 
                "Error: System should not have redirected with an empty email field!");

        } catch (Exception e) {
                        WebElement emailField = driver.findElement(By.id("email"));
            String validationMsg = emailField.getAttribute("validationMessage");
            
            if (validationMsg != null && !validationMsg.isEmpty()) {
                System.out.println("HTML5 Validation blocked the form: " + validationMsg);
            } else {
                Assert.fail("Test Failed: No error message or browser validation appeared for empty email.");
            }
        }
    }
}