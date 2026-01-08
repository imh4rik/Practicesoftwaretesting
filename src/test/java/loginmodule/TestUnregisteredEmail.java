package loginmodule;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestUnregisteredEmail extends Baseclass_log {

    @Test
    public void testLoginWithUnknownEmail() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().to("https://practicesoftwaretesting.com/auth/login");

                        String unknownEmail = "user_" + System.currentTimeMillis() + "@notreal.com";
        driver.findElement(By.id("email")).sendKeys(unknownEmail);

                driver.findElement(By.id("password")).sendKeys("TestPass123!");

                WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Login']"));
        loginBtn.click();

                try {
                        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert-danger, .help-block, .invalid-feedback")
            ));

            String message = errorMsg.getText();
            System.out.println("Validation Message Found: " + message);

                        Assert.assertTrue(message.toLowerCase().contains("invalid") || message.toLowerCase().contains("unauthorized"), 
                "Expected an 'invalid' credentials message, but found: " + message);
            
                        Assert.assertTrue(driver.getCurrentUrl().contains("login"), 
                "Error: System redirected away from login page using an unknown email!");

        } catch (Exception e) {
            Assert.fail("Test Failed: No error message appeared for an email not in the system.");
        }
    }
}