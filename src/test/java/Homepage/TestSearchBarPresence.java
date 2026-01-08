package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestSearchBarPresence extends Baseclass_Home {

    @Test
    public void verifySearchBarIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                        try {
            WebElement searchBar = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("search-query")
            ));

                        boolean isVisible = searchBar.isDisplayed();
            System.out.println("Is Search Bar visible? " + isVisible);
            Assert.assertTrue(isVisible, "Search bar is in the code but not visible on the screen!");

                        boolean isEnabled = searchBar.isEnabled();
            System.out.println("Is Search Bar enabled? " + isEnabled);
            Assert.assertTrue(isEnabled, "Search bar is disabled and cannot be typed into!");

                                    String placeholder = searchBar.getAttribute("placeholder");
            System.out.println("Search Bar Placeholder: " + placeholder);
            Assert.assertNotNull(placeholder, "Search bar is missing a placeholder attribute!");

        } catch (Exception e) {
            Assert.fail("Search bar was not found on the homepage within 10 seconds.");
        }
    }
}