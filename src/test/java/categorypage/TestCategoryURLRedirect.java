package categorypage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestCategoryURLRedirect extends Baseclass_category {

    @Test
    public void verifyCategoryURLPath() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                String initialUrl = driver.getCurrentUrl();
        Thread.sleep(1000);

                WebElement categoriesMenu = wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("[data-test='nav-categories']")
        ));
        categoriesMenu.click();
        Thread.sleep(500); 

        WebElement handToolsLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("[data-test='nav-hand-tools']")
        ));
        handToolsLink.click();

                        wait.until(ExpectedConditions.urlContains("/category/hand-tools"));
        
                Thread.sleep(2000); 

        String finalUrl = driver.getCurrentUrl();
        System.out.println("Observed Redirect URL: " + finalUrl);

                        Assert.assertTrue(finalUrl.contains("/category/hand-tools"), 
            "URL Redirect failed! Expected /category/hand-tools but got: " + finalUrl);
        
        Assert.assertNotEquals(finalUrl, initialUrl, "URL stayed on the homepage.");

        System.out.println("SUCCESS: URL verified correctly as " + finalUrl);
    }
}