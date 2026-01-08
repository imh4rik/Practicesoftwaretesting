package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TestDuplicateProducts extends Baseclass_Home {

    @Test
    public void verifyNoDuplicateProductsOnHome() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='product-name']")));

                List<WebElement> productElements = driver.findElements(By.cssSelector("[data-test='product-name']"));
        System.out.println("Total products found on page: " + productElements.size());

                Set<String> productSet = new HashSet<>();
        boolean duplicateExists = false;

        for (WebElement element : productElements) {
            String name = element.getText().trim();
            
                        if (!productSet.add(name)) {
                System.err.println("Duplicate product found: " + name);
                duplicateExists = true;
            }
        }

                Assert.assertFalse(duplicateExists, "Test Failed: There are duplicate product listings on the homepage.");
        
        System.out.println("Check complete. All " + productSet.size() + " products are unique.");
    }
}