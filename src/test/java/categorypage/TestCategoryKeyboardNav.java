package categorypage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestCategoryKeyboardNav extends Baseclass_category {

    @Test
    public void verifyKeyboardNavigationWithVisualPauses() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Actions action = new Actions(driver);
        JavascriptExecutor js = (JavascriptExecutor) driver;

                WebElement categoriesMenu = wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("[data-test='nav-categories']")
        ));

                categoriesMenu.sendKeys(Keys.ENTER);
        System.out.println("Step 1: Opened menu using ENTER key.");
        Thread.sleep(1500); 
                        for (int i = 1; i <= 3; i++) {
            action.sendKeys(Keys.ARROW_DOWN).perform();
            
                        WebElement currentFocus = driver.switchTo().activeElement();
            js.executeScript("arguments[0].style.border='3px solid red'", currentFocus);
            
            System.out.println("Focus moved to: " + currentFocus.getText());
            Thread.sleep(1000);             
                        js.executeScript("arguments[0].style.border='none'", currentFocus);
        }

                action.sendKeys(Keys.ENTER).perform();
        System.out.println("Step 3: Selected category via Keyboard.");
        Thread.sleep(2000); 
                wait.until(ExpectedConditions.urlContains("category"));
        Assert.assertTrue(driver.getCurrentUrl().contains("category"), "Navigation failed!");
    }
}