package oct27;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
public class AdvanceReports {
	WebDriver driver;
	ExtentReports reports =new ExtentReports("./target/ExtentReport/Demo.html");
	ExtentTest logger;
@BeforeMethod
public void setup() {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().deleteAllCookies();
	driver.get("https://google.com");
}
@Test
public void PassTest() {
	//Start test case here
	logger = reports.startTest("Pass Test Case");
	logger.assignAuthor("Lakshmi");
	String Expected = "google";
	String Actual = driver.getTitle();
	logger.log(LogStatus.INFO,Expected+"-----"+Actual);
	if(Actual.equalsIgnoreCase(Expected)) {
		logger.log(LogStatus.PASS, "Title is Matching");
	}	
}
@Test
public void FailTest() {
	//Start test case here
	logger =reports.startTest("Fail test Case");
	logger.assignAuthor("Lakshmi");
	String Expected = "gmail";
	String Actual = driver.getTitle();
	logger.log(LogStatus.INFO, Expected+"----"+ Actual);
	if(Actual.equalsIgnoreCase(Expected)) {
		logger.log(LogStatus.PASS,"Title is Matching");
	}else {
		logger.log(LogStatus.FAIL, "Title is Not Matching");
	}
}
@AfterMethod
public void teardown() {
	reports.endTest(logger);
	reports.flush();
	driver.quit();
}
}
