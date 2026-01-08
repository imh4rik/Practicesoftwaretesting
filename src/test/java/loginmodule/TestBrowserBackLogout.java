package loginmodule;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestBrowserBackLogout extends Baseclass_log {

    @Test
    public void testSessionInvalidationOnBrowserBack() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                driver.navigate().to("https://practicesoftwaretesting.com/auth/login");
        driver.findElement(By.id("email")).sendKeys("harikalavoor444@gmail.com");
        driver.findElement(By.id("password")).sendKeys("myPass1224!");
        driver.findElement(By.cssSelector("input.btnSubmit")).click();

                wait.until(ExpectedConditions.urlContains("account"));
        System.out.println("Step 1: Logged in and reached Account page.");

                WebElement navMenu = wait.until(ExpectedConditions.elementToBeClickable(By.id("menu")));
        navMenu.click(); 
        WebElement signOutBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='nav-sign-out']")));
        signOutBtn.click();
        
                wait.until(ExpectedConditions.urlContains("login"));
        System.out.println("Step 2: Logged out successfully.");

                driver.navigate().back();
        System.out.println("Step 3: Clicked Browser Back button.");

       
        try {
            Thread.sleep(2000);         } catch (InterruptedException e) {}

        String currentUrl = driver.getCurrentUrl();
        System.out.println("URL after clicking Back: " + currentUrl);

                boolean isSecure = !currentUrl.contains("account") || 
                           driver.findElements(By.cssSelector("[data-test='nav-sign-in']")).size() > 0;

        Assert.assertTrue(isSecure, "SECURITY VULNERABILITY: User was able to access the Account page via Browser Back after logout!");
        
        if (isSecure) {
            System.out.println("TEST PASSED: Session is invalidated. Browser back did not restore the active session.");
        }
    }
}