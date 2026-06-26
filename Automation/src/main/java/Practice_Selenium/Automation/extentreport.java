package Practice_Selenium.Automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest; // Added for flush
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class extentreport {
    ExtentReports extent;

    @BeforeTest
    public void configExtent() {
        // Using File.separator makes this code work flawlessly on BOTH Mac and Windows
        String pathString = System.getProperty("user.dir") + java.io.File.separator + "reports" + java.io.File.separator + "index.html";
        
        ExtentSparkReporter reporter = new ExtentSparkReporter(pathString);
        reporter.config().setReportName("Web Automation Results");
        reporter.config().setDocumentTitle("Test Results");
        
        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester", "Rahul Shetty");
    }
    @Test
    public void initialdemo1() {
        ExtentTest test = extent.createTest("Initial Demo");
        
        // Add these two lines to run Chrome without a visible UI
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new"); 
        
        // Pass the options into your ChromeDriver
        WebDriver driver = new ChromeDriver(options);
        
        driver.get("https://rahulshettyacademy.com/practice");
        System.out.println(driver.getTitle());
        
        test.pass("Navigated to the practice page successfully.");
        driver.quit();
    }
    
    @Test
    public void initialdemo() {
        // Capture the test instance so you can log test statuses (Pass/Fail) later
        ExtentTest test = extent.createTest("Initial Demo");
        
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/practice");
        System.out.println(driver.getTitle());
        
        test.pass("Navigated to the practice page successfully."); // Optional: Explicitly pass the test
        driver.quit(); // Best practice to close browser sessions
    }

    @AfterTest
    public void tearDownReport() {
        // This ensures the report writes smoothly after all tests complete
        if (extent != null) {
            extent.flush();
        }
    }
}