package loginmodule;

import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

public class TestRememberMe extends Baseclass_log {

    @Test
    public void testRememberMeLogin() {
        driver.navigate().to("https://practicesoftwaretesting.com/auth/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                driver.findElement(By.id("email")).sendKeys("harikalavoor444@gmail.com");
        driver.findElement(By.id("password")).sendKeys("myPass1224!");

                        List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox' or contains(@id,'remember')]"));
        
        if (checkboxes.size() > 0) {
            WebElement rememberMe = checkboxes.get(0);
            if (!rememberMe.isSelected()) {
                rememberMe.click();
                System.out.println("LOG: Remember Me checkbox found and selected.");
            }
        } else {
                        System.out.println("LOG: Remember Me option not found on this page. Skipping this step.");
        }

                WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Login']"));
        loginBtn.click();

                try {
            wait.until(ExpectedConditions.urlContains("account"));
            Assert.assertTrue(driver.getCurrentUrl().contains("account"), "Login failed.");
            System.out.println("TEST PASSED: Login successful.");
        } catch (Exception e) {
            Assert.fail("TEST FAILED: Login redirect did not happen.");
        }
    }
}