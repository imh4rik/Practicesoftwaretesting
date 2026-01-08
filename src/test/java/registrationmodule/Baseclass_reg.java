package registrationmodule;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.google.common.io.Files;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Baseclass_reg {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {
                ChromeOptions options = new ChromeOptions();
        
                Map<String, Object> prefs = new HashMap<String, Object>();
        
                prefs.put("autofill.profile_enabled", false);
        
                prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        
                options.setExperimentalOption("prefs", prefs);
        
                driver = new ChromeDriver(options);
        
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://practicesoftwaretesting.com");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (ITestResult.FAILURE == result.getStatus()) {
            System.out.println("Test Failed: " + result.getName() + ". Capturing screenshot...");
            captureScreenshot(result.getName());
        }
        
        if (driver != null) {
            driver.quit();
        }
    }

    public void captureScreenshot(String testName) {
        if (driver == null) return;
        
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        
                String folderPath = System.getProperty("user.dir") + "/src/test/resources/screenshots/";
        
                File directory = new File(folderPath);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        String destPath = folderPath + testName + "_" + timestamp + ".png";
        File finalDestination = new File(destPath);
        
        try {
            Files.copy(source, finalDestination);
            System.out.println("Screenshot saved at: " + destPath);
        } catch (IOException e) {
            System.out.println("Could not save screenshot: " + e.getMessage());
        }
    }
}