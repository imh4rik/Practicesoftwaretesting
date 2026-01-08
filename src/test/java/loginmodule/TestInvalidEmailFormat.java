package loginmodule;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

public class TestInvalidEmailFormat extends Baseclass_log {

    @Test
    public void testInvalidEmailLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().to("https://practicesoftwaretesting.com/auth/login");

                WebElement emailField = driver.findElement(By.id("email"));
        emailField.sendKeys("abc.com");

                driver.findElement(By.id("password")).sendKeys("myPass1224!");

                WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Login']"));
        loginBtn.click();

                try {
                        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert, .invalid-feedback, .help-block")
            ));

            String message = error.getText().toLowerCase();
            System.out.println("Validation Message Found: " + message);

                        Assert.assertTrue(message.contains("email") || message.contains("invalid"), 
                "Expected an email validation error, but got: " + message);

        } catch (Exception e) {
                        String browserValidation = emailField.getAttribute("validationMessage");
            
            if (browserValidation != null && !browserValidation.isEmpty()) {
                System.out.println("Browser (HTML5) blocked submit with message: " + browserValidation);
            } else {
                                Assert.assertTrue(driver.getCurrentUrl().contains("login"), 
                    "The system accepted an invalid email format and redirected!");
            }
        }
    }
}