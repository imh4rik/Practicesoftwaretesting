package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestEmptySearch extends Baseclass_Home {

    @Test
    public void testSearchWithEmptyInput() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                WebElement searchBar = wait.until(ExpectedConditions.elementToBeClickable(By.id("search-query")));
        searchBar.clear();
        
                driver.findElement(By.cssSelector("[data-test='search-submit']")).click();
        System.out.println("Submitting an empty search...");

                        try {
                        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("card")));
            
                        int productCount = driver.findElements(By.className("card")).size();
            System.out.println("Products displayed after empty search: " + productCount);

                        Assert.assertTrue(productCount > 0, "Empty search resulted in 0 products. It should show the full list.");
            
        } catch (Exception e) {
                        String validationMsg = searchBar.getAttribute("validationMessage");
            if (validationMsg != null && !validationMsg.isEmpty()) {
                System.out.println("Browser prevented empty search: " + validationMsg);
            } else {
                Assert.fail("Empty search failed to return products or show a validation message.");
            }
        }
        
        System.out.println("TEST PASSED: Empty search handled correctly.");
    }
}