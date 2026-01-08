package registrationmodule;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

public class TestwithBlankRegistration extends Baseclass_reg {

    @Test
    public void testSubmitBlankForm() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                driver.findElement(By.cssSelector("[data-test='nav-sign-in']")).click();
        driver.findElement(By.cssSelector("[data-test='register-link']")).click();

                        WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
        
        System.out.println("Clicking Register button with all fields blank...");
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", submitButton);

                try {
                                    WebElement firstError = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert, .invalid-feedback, .text-danger")
            ));

                        List<WebElement> allErrors = driver.findElements(By.cssSelector(".alert, .invalid-feedback, .text-danger"));
            
            System.out.println("Number of validation errors found: " + allErrors.size());
            for (WebElement error : allErrors) {
                if(error.isDisplayed()) {
                    System.out.println("Visible Error: " + error.getText());
                }
            }

                        Assert.assertTrue(allErrors.size() > 0, "No validation errors were shown for a blank form!");
            Assert.assertTrue(driver.getCurrentUrl().contains("register"), "Error: The system redirected away from registration despite blank fields!");

        } catch (Exception e) {
            Assert.fail("Test Failed: The system did not show any validation errors when submitting a blank form.");
        }
    }
}