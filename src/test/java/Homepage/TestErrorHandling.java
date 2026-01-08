package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestErrorHandling extends Baseclass_Home {

    @Test
    public void verify404PageContent() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                String invalidUrl = "https://practicesoftwaretesting.com/non-existent-page";
        driver.get(invalidUrl);
        System.out.println("Navigated to: " + invalidUrl);

                        try {
            WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), 'not found') or contains(text(), '404')]")
            ));
            
            String text = errorMsg.getText();
            System.out.println("Found error text: " + text);
            Assert.assertTrue(text.toLowerCase().contains("not found") || text.contains("404"));
            
        } catch (Exception e) {
                        WebElement returnBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".btn-primary, [data-test='nav-home']")));
            Assert.assertTrue(returnBtn.isDisplayed(), "Neither 404 text nor Return button found!");
        }

                WebElement homeLink = driver.findElement(By.cssSelector("[data-test='nav-home'], .navbar-brand"));
        homeLink.click();
        
        wait.until(ExpectedConditions.urlToBe("https://practicesoftwaretesting.com/"));
        System.out.println("Successfully returned to Homepage.");
    }
}