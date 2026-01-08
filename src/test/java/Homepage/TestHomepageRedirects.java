package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestHomepageRedirects extends Baseclass_Home {

    @Test
    public void testMenuRedirects() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                System.out.println("Checking Contact Redirect...");
        WebElement contactLink = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='nav-contact']")));
        contactLink.click();
        
                wait.until(ExpectedConditions.urlContains("/contact"));
        Assert.assertTrue(driver.getCurrentUrl().contains("contact"), "Failed to redirect to Contact page!");

                System.out.println("Checking Login Redirect...");
        WebElement loginLink = driver.findElement(By.cssSelector("[data-test='nav-sign-in']"));
        loginLink.click();
        
        wait.until(ExpectedConditions.urlContains("/login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("login"), "Failed to redirect to Login page!");

                        System.out.println("Checking Logo Redirect back to Home...");
        WebElement logo = driver.findElement(By.cssSelector(".navbar-brand"));
        logo.click();
        
                Assert.assertEquals(driver.getCurrentUrl(), "https://practicesoftwaretesting.com/", "Logo did not redirect back to Home!");

        System.out.println("TEST PASSED: All major redirects are working.");
    }
}