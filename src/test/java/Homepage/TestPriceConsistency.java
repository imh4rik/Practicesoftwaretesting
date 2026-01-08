package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestPriceConsistency extends Baseclass_Home {

    @Test
    public void verifyHomepageAndProductPagePrice() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

                        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='product-name']")));

                String homepageName = driver.findElement(By.cssSelector(".card:first-child [data-test='product-name']")).getText();
        String homepagePrice = driver.findElement(By.cssSelector(".card:first-child [data-test='product-price']")).getText();
        
        System.out.println("Homepage Product: " + homepageName);
        System.out.println("Homepage Price: " + homepagePrice);

                        WebElement firstProduct = driver.findElement(By.className("card"));
        firstProduct.click();

                        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='product-price']")));
        
        String detailsPrice = driver.findElement(By.cssSelector("[data-test='product-price']")).getText();
        System.out.println("Product Details Price: " + detailsPrice);

                Assert.assertEquals(homepagePrice, detailsPrice, 
            "Price mismatch for: " + homepageName);
        
        System.out.println("SUCCESS: Prices are consistent.");
    }
}