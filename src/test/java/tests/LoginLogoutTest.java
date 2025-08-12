package tests;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import utilities.ERUtility;

public class LoginLogoutTest {
	WebDriver driver;
    ExtentReports extent;
    ExtentTest test;

    @BeforeSuite
    public void setupReport() {
    	String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		String reportName = "OrangeHRMLoginReport-" + timeStamp + ".html";
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(".\\reports\\" + reportName);
        sparkReporter.config().setDocumentTitle("OrangeHRM Automation Report");
        sparkReporter.config().setReportName("OrangeHRM Functional Testing");
        sparkReporter.config().setTheme(Theme.DARK);
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
    }

    @BeforeMethod
    public void setup(Method method) {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        test = extent.createTest(method.getName());
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return ERUtility.getData("src/test/resources/LoginDDT.xlsx", "Sheet1");
    }

    @Test(dataProvider = "loginData")
    public void testLoginLogout(String username, String password) {
        try {
        	driver.findElement(By.name("username")).sendKeys(username);
            driver.findElement(By.name("password")).sendKeys(password);
            driver.findElement(By.xpath("//button[@type='submit']")).click();
            Thread.sleep(2000);

            if (username.equals("Admin") && password.equals("admin123")) {
                //WebElement welcome = driver.findElement(By.id("welcome"));
            	boolean dashboard=driver.findElement(By.xpath("//h6[normalize-space()='Dashboard']")).isDisplayed();
                Assert.assertTrue(dashboard, "Valid login should succeed");
                captureScreenshot("ValidLogin_" + username + "_" + password);
                Thread.sleep(2000);
                driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
				driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
				Thread.sleep(2000);
                test.pass("Valid login passed and logout successful");
            } else {
            	//boolean errorDisplayed = driver.findElement(By.xpath("//p[contains(text(),'Invalid credentials')]")).isDisplayed();
            	//boolean errorDisplayed = driver.findElement(By.xpath("//p[normalize-space()='Invalid credentials']")).isDisplayed();
                Assert.assertTrue(false, "Invalid login should fail and show error message");
                captureScreenshot("InvalidLogin_" + username + "_" + password);
                test.fail("Invalid login detected as expected");
            }
        } catch (Exception e) {
        	captureScreenshot("Exception_" + username + "_" + password);
            test.fail("Test failed due to exception: " + e.getMessage());
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    public void captureScreenshot(String fileName) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(src, new File("screenshots/" + fileName + ".png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    @AfterSuite
    public void flushReport() {
        extent.flush();
    }

}
