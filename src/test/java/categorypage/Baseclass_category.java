package categorypage;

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

public class Baseclass_category {

    protected WebDriver driver;
    protected String baseUrl = "https://practicesoftwaretesting.com/";

    @BeforeMethod
    public void setup() {
                ChromeOptions options = new ChromeOptions();
        
                options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get(baseUrl);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
                if (ITestResult.FAILURE == result.getStatus()) {
            captureScreenshot(result.getName());
        }
        
        if (driver != null) {
            driver.quit();
        }
    }

    public void captureScreenshot(String testName) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        
        String folderPath = System.getProperty("user.dir") + "/src/test/resources/screenshots/homepage/";
        File directory = new File(folderPath);
        if (!directory.exists()) directory.mkdirs();

        try {
            Files.copy(source, new File(folderPath + testName + "_" + timestamp + ".png"));
            System.out.println("Saved failure screenshot to: " + folderPath);
        } catch (IOException e) {
            System.out.println("Failed to capture screenshot: " + e.getMessage());
        }
    }
}