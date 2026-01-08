package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestAddToCart extends Baseclass_Home {

    @Test
    public void testAddProductToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15)); 
        JavascriptExecutor js = (JavascriptExecutor) driver;

                WebElement firstProduct = wait.until(ExpectedConditions.elementToBeClickable(By.className("card")));
        firstProduct.click();
        System.out.println("Step 1: Clicked on a product.");

                        try {
            WebElement addToCartBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("[data-test='add-to-cart'], #btn-add-to-cart")
            ));

                        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", addToCartBtn);
            
                        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
            System.out.println("Step 2: Clicked Add to Cart.");

                                    WebElement cartBadge = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test='cart-quantity'], .badge")
            ));

                        wait.until(ExpectedConditions.textToBePresentInElement(cartBadge, "1"));
            
            String quantity = cartBadge.getText();
            System.out.println("Current items in cart: " + quantity);

            Assert.assertEquals(quantity, "1", "Cart quantity did not update correctly!");
            System.out.println("TEST PASSED: Product successfully added to cart.");

        } catch (Exception e) {
                        Assert.fail("TEST FAILED: Add to Cart button was not found or badge did not update. " + e.getMessage());
        }
    }
}