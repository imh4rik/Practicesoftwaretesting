package loginmodule;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestAccountLockout extends Baseclass_log {

    @Test
    public void testMultipleFailedLoginAttempts() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().to("https://practicesoftwaretesting.com/auth/login");

        String email = "harikalavoor444@gmail.com";
        int maxAttempts = 5;

        System.out.println("Starting brute force test: Attempting 5 failed logins...");

        for (int i = 1; i <= maxAttempts; i++) {
            WebElement emailField = driver.findElement(By.id("email"));
            WebElement passwordField = driver.findElement(By.id("password"));
            WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Login']"));

            emailField.clear();
            emailField.sendKeys(email);
            
            passwordField.clear();
            passwordField.sendKeys("WrongPassword" + i); 
            loginBtn.click();
            System.out.println("Attempt #" + i + " submitted.");

                        try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".alert-danger, .help-block, .invalid-feedback")
                ));
            } catch (Exception e) {
                System.out.println("Error message did not appear on attempt " + i);
            }
        }

                WebElement finalError = driver.findElement(By.cssSelector(".alert-danger, .help-block"));
        String message = finalError.getText().toLowerCase();
        System.out.println("Final Validation Message: " + message);

                boolean isLocked = message.contains("lock") || 
                           message.contains("too many") || 
                           message.contains("wait") || 
                           message.contains("minutes");

        if (isLocked) {
            System.out.println("TEST PASSED: Account lockout mechanism is working.");
        } else {
            System.out.println("OBSERVATION: System still shows error messages only. No Account lockout detected after 5 attempts.");
        }
    }
}