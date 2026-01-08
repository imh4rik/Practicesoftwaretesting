package loginmodule;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

public class TestBlankLogin extends Baseclass_log {

    @Test
    public void testLoginWithBlankFields() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().to("https://practicesoftwaretesting.com/auth/login");

                WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Login']"));
        
                loginBtn.click();
        System.out.println("Clicked Login button with blank email and password.");

                try {
                                    wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert-danger, .invalid-feedback, .help-block")
            ));

                        List<WebElement> errorMessages = driver.findElements(By.cssSelector(".alert-danger, .invalid-feedback, .help-block"));
            
            System.out.println("Number of validation errors found: " + errorMessages.size());
            for (WebElement error : errorMessages) {
                System.out.println("Error displayed: " + error.getText());
            }

                        Assert.assertTrue(errorMessages.size() > 0, "No validation errors appeared for blank fields!");
            Assert.assertTrue(driver.getCurrentUrl().contains("login"), 
                "Error: System redirected away from login page despite blank fields!");

        } catch (Exception e) {
                        WebElement emailField = driver.findElement(By.id("email"));
            String validationMsg = emailField.getAttribute("validationMessage");
            
            if (validationMsg != null && !validationMsg.isEmpty()) {
                System.out.println("HTML5 Browser validation detected: " + validationMsg);
            } else {
                Assert.fail("Test Failed: No error messages or browser validation appeared for blank fields.");
            }
        }
    }
}