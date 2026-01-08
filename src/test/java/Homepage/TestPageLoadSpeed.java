package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestPageLoadSpeed extends Baseclass_Home {

    @Test
    public void verifyPageLoadTime() {
                long startTime = System.currentTimeMillis();
        System.out.println("Starting page load timer...");

                driver.get("https://practicesoftwaretesting.com/");

                        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("card")));

                long endTime = System.currentTimeMillis();

                double durationInSeconds = (endTime - startTime) / 1000.0;
        System.out.println("Page load took: " + durationInSeconds + " seconds");

                Assert.assertTrue(durationInSeconds <= 3.0, 
            "Performance Issue: Page took " + durationInSeconds + " seconds to load (Limit: 3s)");
        
        System.out.println("TEST PASSED: Performance is within acceptable limits.");
    }
}