package loginmodule;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestIncorrectPassword extends Baseclass_log {

    @Test
    public void testLoginWithWrongPassword() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().to("https://practicesoftwaretesting.com/auth/login");

                driver.findElement(By.id("email")).sendKeys("harikalavoor444@gmail.com");

                driver.findElement(By.id("password")).sendKeys("WrongPass123!");

                WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Login']"));
        loginBtn.click();

                try {
                        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert-danger, .help-block, .invalid-feedback")
            ));

            String message = errorMsg.getText();
            System.out.println("Validation Message Found: " + message);

                        Assert.assertTrue(message.toLowerCase().contains("invalid") || message.toLowerCase().contains("unauthorized"), 
                "The error message did not appear as expected. Found: " + message);
            
                        Assert.assertTrue(driver.getCurrentUrl().contains("login"), 
                "Error: System redirected to account page despite incorrect password!");

        } catch (Exception e) {
            Assert.fail("Test Failed: No error message appeared for an incorrect password.");
        }
    }
}