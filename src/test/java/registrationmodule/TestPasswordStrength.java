package registrationmodule;

import org.openqa.selenium.By;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestPasswordStrength extends Baseclass_reg {

    @Test
    public void testWeakPasswordRegistration() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(By.cssSelector("[data-test='nav-sign-in']")).click();
        driver.findElement(By.cssSelector("[data-test='register-link']")).click();

        String uniqueEmail = "harik1224" + "@gmail.com";
        String weakPassword = "123"; 

        fillRegistrationForm("Steve", "Harrington", "1995-05-20", uniqueEmail, weakPassword);

                WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", submitButton);

        try {
                        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert, .invalid-feedback, .text-danger")
            ));

            String actualError = errorMsg.getText();
            System.out.println("Validation caught weak password: " + actualError);

                                                Assert.assertTrue(driver.getCurrentUrl().contains("register"), "Error: Page redirected. Weak password was accepted!");
            Assert.assertFalse(actualError.isEmpty(), "Error: No validation text was found.");

        } catch (Exception e) {
            Assert.fail("Test Failed: No validation error appeared for a weak password.");
        }
    }

  
    private void fillRegistrationForm(String fname, String lname, String dob, String email, String pass) {
        driver.findElement(By.id("first_name")).sendKeys(fname);
        driver.findElement(By.id("last_name")).sendKeys(lname);
        driver.findElement(By.id("dob")).sendKeys(dob);
        driver.findElement(By.xpath("//input[@id='street']")).sendKeys("546 low lane");
        driver.findElement(By.xpath("//input[@id='postal_code']")).sendKeys("56001");
        driver.findElement(By.xpath("//input[@id='city']")).sendKeys("Hawkins");
        driver.findElement(By.xpath("//input[@id='state']")).sendKeys("Indiana");

        Select countrySelect = new Select(driver.findElement(By.xpath("//select[@id='country']")));
        countrySelect.selectByValue("US");

        driver.findElement(By.id("phone")).sendKeys("9876543210");
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("password")).sendKeys(pass);
    }
}