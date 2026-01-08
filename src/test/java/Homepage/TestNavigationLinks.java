package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestNavigationLinks extends Baseclass_Home {

    @Test
    public void testAllNavigationLinks() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                System.out.println("Clicking Contact link...");
        driver.findElement(By.cssSelector("[data-test='nav-contact']")).click();
        
                wait.until(ExpectedConditions.urlContains("contact"));
        Assert.assertTrue(driver.getCurrentUrl().contains("contact"), "Failed to reach Contact page!");
        
                driver.navigate().back();

                System.out.println("Clicking Login link...");
        driver.findElement(By.cssSelector("[data-test='nav-sign-in']")).click();
        
                wait.until(ExpectedConditions.urlContains("login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("login"), "Failed to reach Login page!");

                System.out.println("Clicking Register link...");
        driver.findElement(By.cssSelector("[data-test='register-link']")).click();
        
                wait.until(ExpectedConditions.urlContains("register"));
        Assert.assertTrue(driver.getCurrentUrl().contains("register"), "Failed to reach Register page!");

                System.out.println("Clicking Home link...");
        driver.findElement(By.cssSelector("[data-test='nav-home']")).click();
        
                Assert.assertEquals(driver.getCurrentUrl(), "https://practicesoftwaretesting.com/", "Failed to reach Home page!");

        System.out.println("All navigation tests completed successfully!");
    }
}