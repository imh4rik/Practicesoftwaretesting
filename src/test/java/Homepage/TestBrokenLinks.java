package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class TestBrokenLinks extends Baseclass_Home {

    @Test
    public void verifyNoBrokenLinks() {
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total links found: " + links.size());

        int internalBrokenLinks = 0;

        for (WebElement linkElement : links) {
            String url = linkElement.getAttribute("href");

            if (url == null || url.isEmpty() || url.startsWith("#") || url.contains("javascript")) {
                continue;
            }

            try {
                HttpURLConnection huc = (HttpURLConnection) (new URL(url).openConnection());
                
                                huc.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) Chrome/120.0.0.0");
                huc.setRequestMethod("HEAD"); 
                huc.setConnectTimeout(5000);
                huc.connect();

                int responseCode = huc.getResponseCode();

                if (responseCode >= 400) {
                                        if (url.contains("practicesoftwaretesting.com")) {
                        System.err.println("CRITICAL BROKEN LINK [" + responseCode + "]: " + url);
                        internalBrokenLinks++;
                    } else {
                        System.out.println("External Link Warning [" + responseCode + "]: " + url);
                    }
                } else {
                    System.out.println("Status [" + responseCode + "]: " + url);
                }

            } catch (Exception e) {
                System.out.println("Skip (Connection Error): " + url);
            }
        }

                Assert.assertEquals(internalBrokenLinks, 0, "Found " + internalBrokenLinks + " critical internal broken links!");
    }
}