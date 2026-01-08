package loginmodule;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Clipboard;

public class TestPastePassword extends Baseclass_log {

    @Test
    public void testPastePasswordLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().to("https://practicesoftwaretesting.com/auth/login");

                String passwordToPaste = "myPass1224!";
        StringSelection stringSelection = new StringSelection(passwordToPaste);
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        clipboard.setContents(stringSelection, null);

                driver.findElement(By.id("email")).sendKeys("harikalavoor444@gmail.com");

                WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.click(); 
                        passwordField.sendKeys(Keys.CONTROL + "v");
        
        System.out.println("Password pasted into the field successfully.");

                WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Login']"));
        loginBtn.click();

                try {
            wait.until(ExpectedConditions.urlContains("account"));
            Assert.assertTrue(driver.getCurrentUrl().contains("account"), "Login failed after pasting password.");
            System.out.println("TEST PASSED: Login successful via Copy-Paste.");
        } catch (Exception e) {
            Assert.fail("TEST FAILED: Could not login. The field might have 'paste' disabled or the password was incorrect.");
        }
    }
}