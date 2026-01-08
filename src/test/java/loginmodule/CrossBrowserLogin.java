package loginmodule;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class CrossBrowserLogin extends Baseclass_log {

    @Test
    public void testLogin() {
        driver.get("https://practicesoftwaretesting.com/auth/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(By.id("email")).sendKeys("harikalavoor444@gmail.com");
        driver.findElement(By.id("password")).sendKeys("myPass1224!");
        driver.findElement(By.cssSelector("input.btnSubmit")).click();

        wait.until(ExpectedConditions.urlContains("account"));
        Assert.assertTrue(driver.getCurrentUrl().contains("account"), "Login failed!");
        System.out.println("Login successful on browser: " + driver.getClass().getSimpleName());
    }
}