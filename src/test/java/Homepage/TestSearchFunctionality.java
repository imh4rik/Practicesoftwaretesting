package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

public class TestSearchFunctionality extends Baseclass_Home {

    @Test
    public void testSearchByKeyword() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String searchKeyword = "Hammer";

                WebElement searchBar = wait.until(ExpectedConditions.elementToBeClickable(By.id("search-query")));
        searchBar.clear();
        searchBar.sendKeys(searchKeyword);
        
                driver.findElement(By.cssSelector("[data-test='search-submit']")).click();
        System.out.println("Searching for: " + searchKeyword);

                        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector(".card-title"), "Hammer"));

                List<WebElement> productNames = driver.findElements(By.cssSelector(".card-title"));
        System.out.println("Number of products found: " + productNames.size());

                Assert.assertTrue(productNames.size() > 0, "No products found for: " + searchKeyword);

        for (WebElement product : productNames) {
            String name = product.getText();
            System.out.println("Found product: " + name);
            
            Assert.assertTrue(name.toLowerCase().contains(searchKeyword.toLowerCase()), 
                "Search result mismatch! Found: " + name);
        }
    }
}