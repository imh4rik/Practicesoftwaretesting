package categorypage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestCategoryNavigation extends Baseclass_category {

    @Test
    public void verifyAllCategoryLinks() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        String[] categories = {
            "nav-hand-tools", 
            "nav-power-tools", 
            "nav-rentals", 
            "nav-special-tools", 
            "nav-other"
        };

        for (String catTag : categories) {
            System.out.println("--- Navigating to: " + catTag + " ---");

                        WebElement categoriesMenu = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='nav-categories']")));
            categoriesMenu.click();

                        WebElement subCatLink = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='" + catTag + "']")));
            String expectedPart = subCatLink.getText().trim();
            subCatLink.click();

                        wait.until(ExpectedConditions.urlContains(catTag.replace("nav-", "")));
            
                                    wait.until(ExpectedConditions.or(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".card")),
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("[data-test='search_completed']")),
                ExpectedConditions.presenceOfElementLocated(By.xpath("//*[contains(text(), 'no products') or contains(text(), 'There are no')]"))
            ));

            Thread.sleep(1500); 
                        WebElement titleElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1, [data-test='page-title']")));
            String pageTitle = titleElement.getText();
            
            System.out.println("Loaded Page: " + pageTitle);
            
                        int productCount = driver.findElements(By.cssSelector(".card")).size();
            if(productCount == 0) {
                System.out.println("Note: " + catTag + " is currently empty, but page loaded correctly.");
            } else {
                System.out.println("Products found: " + productCount);
            }

            Assert.assertTrue(pageTitle.toLowerCase().contains(expectedPart.toLowerCase()), 
                "Title mismatch on " + catTag);

                        driver.navigate().back();
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='nav-categories']")));
            Thread.sleep(1000);
        }
        System.out.println("SUCCESS: All categories verified (including empty ones).");
    }
}