package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestScrollToFeatured extends Baseclass_Home {

    @Test
    public void testScrollToProductGrid() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

                        WebElement productGrid = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.cssSelector(".col-md-9")
        ));

                System.out.println("Scrolling to the Product Grid...");
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", productGrid);
        
                        WebElement firstCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.className("card")
        ));

                boolean isDisplayed = firstCard.isDisplayed();
        System.out.println("Are products visible after scroll? " + isDisplayed);
        
        Assert.assertTrue(isDisplayed, "Products were not visible after scrolling to the grid!");
    }
}