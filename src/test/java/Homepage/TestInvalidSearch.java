package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestInvalidSearch extends Baseclass_Home {

    @Test
    public void testSearchWithNoResults() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String invalidKeyword = "zxy123!@#";

                WebElement searchBar = wait.until(ExpectedConditions.elementToBeClickable(By.id("search-query")));
        searchBar.clear();
        searchBar.sendKeys(invalidKeyword);
        
                driver.findElement(By.cssSelector("[data-test='search-submit']")).click();
        System.out.println("Searching for invalid keyword: " + invalidKeyword);

                        try {
                                    WebElement noResultsMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test='search_completed'], .alert-info")
            ));

            String message = noResultsMsg.getText();
            System.out.println("System message: " + message);
            
                        int productCount = driver.findElements(By.className("card")).size();
            System.out.println("Products displayed: " + productCount);

            Assert.assertEquals(productCount, 0, "Error: Products were found for an invalid search term!");
            
        } catch (Exception e) {
            int productCount = driver.findElements(By.className("card")).size();
            Assert.assertEquals(productCount, 0, "Test Failed: Products are still visible for invalid search.");
        }
        
        System.out.println("TEST PASSED: Invalid search handled correctly.");
    }
}