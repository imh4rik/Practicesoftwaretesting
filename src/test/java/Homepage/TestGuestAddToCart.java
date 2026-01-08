package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestGuestAddToCart extends Baseclass_Home {

    @Test
    public void testAddProductAsGuest() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        JavascriptExecutor js = (JavascriptExecutor) driver;

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='product-name']")));

                        WebElement productNameLink = driver.findElement(By.cssSelector("[data-test='product-name']"));
        String selectedName = productNameLink.getText();
        
                js.executeScript("arguments[0].click();", productNameLink);
        System.out.println("Step 1: Clicked on product: " + selectedName);

                wait.until(ExpectedConditions.urlContains("product"));
        System.out.println("Step 2: Reached Product Details page.");

                WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("[data-test='add-to-cart']")
        ));
        
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", addToCartBtn);
        addToCartBtn.click();

                WebElement cartBadge = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("[data-test='cart-quantity']")
        ));
        
                wait.until(ExpectedConditions.textToBePresentInElement(cartBadge, "1"));
        
        System.out.println("Cart Badge Value: " + cartBadge.getText());
        Assert.assertEquals(cartBadge.getText(), "1", "Cart was not updated!");
    }
}