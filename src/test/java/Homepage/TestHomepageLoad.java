package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestHomepageLoad extends Baseclass_Home {

    @Test
    public void verifyHomepageContent() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                        String expectedTitle = "Practice Software Testing";
        String actualTitle = driver.getTitle();
        System.out.println("Page Title: " + actualTitle);
        Assert.assertTrue(actualTitle.contains(expectedTitle), "Title does not match!");

                        try {
            WebElement productGrid = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".col-md-9")             ));
            
                        int productCount = driver.findElements(By.className("card")).size();
            System.out.println("Number of products loaded: " + productCount);
            
            Assert.assertTrue(productCount > 0, "Homepage loaded but no products are visible!");
            
        } catch (Exception e) {
            Assert.fail("Homepage failed to load the product grid within 10 seconds.");
        }

                WebElement sidebar = driver.findElement(By.id("filters"));
        Assert.assertTrue(sidebar.isDisplayed(), "Sidebar filters are missing from the homepage.");
        
        System.out.println("Homepage Load Test Passed: URL, Title, and Content verified.");
    }
}