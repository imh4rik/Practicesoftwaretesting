package categorypage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestCategoryObservation extends Baseclass_category {

    @Test
    public void testSelectCategoryWithVisualPauses() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

                WebElement categoriesMenu = wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("[data-test='nav-categories']")
        ));
        
        js.executeScript("arguments[0].style.border='3px solid yellow'", categoriesMenu);
        System.out.println("Observation: Categories menu located.");
        Thread.sleep(1500); 
                categoriesMenu.click();
        System.out.println("Observation: Dropdown opened.");
        Thread.sleep(1000); 
                WebElement powerToolsLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("[data-test='nav-power-tools']")
        ));
        
        js.executeScript("arguments[0].style.backgroundColor = 'lightblue'", powerToolsLink);
        String catName = powerToolsLink.getText();
        System.out.println("Observation: Target category is: " + catName);
        Thread.sleep(1500); 
                powerToolsLink.click();
        
                wait.until(ExpectedConditions.urlContains("power-tools"));
        System.out.println("Observation: URL updated to /category/power-tools");
        
                WebElement pageTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("[data-test='page-title'], h1")
        ));
        
                js.executeScript("arguments[0].style.border='3px solid green'", pageTitle);
        Thread.sleep(3000); 
                Assert.assertTrue(pageTitle.getText().contains(catName), "Navigation failed to load the correct category page!");
        System.out.println("TEST PASSED: Navigation observed and verified.");
    }
}