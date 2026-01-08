package loginmodule;

import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestLogout extends Baseclass_log {

    @Test
    public void testUserLogout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
                driver.navigate().to("https://practicesoftwaretesting.com/auth/login");
        driver.findElement(By.id("email")).sendKeys("harikalavoor444@gmail.com");
        driver.findElement(By.id("password")).sendKeys("myPass1224!");
        driver.findElement(By.cssSelector("input.btnSubmit")).click();

                wait.until(ExpectedConditions.urlContains("account"));
        System.out.println("Login successful.");

        try {
            WebElement navMenu = wait.until(ExpectedConditions.elementToBeClickable(By.id("menu")));
            navMenu.click(); 
            
                                    WebElement signOutBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-test='nav-sign-out']")
            ));
            
            signOutBtn.click();
            System.out.println("Sign Out clicked.");

                                    wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("login"),
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='nav-sign-in']"))
            ));
            
            System.out.println("TEST PASSED: Successfully logged out.");

        } catch (Exception e) {
                        System.out.println("Current URL at failure: " + driver.getCurrentUrl());
            Assert.fail("Logout failed. The 'Sign Out' button was either not clickable or the redirect didn't happen.");
        }
    }
}