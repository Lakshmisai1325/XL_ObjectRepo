package oct22.ObjectRepository;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo {
	WebDriver driver;
	Properties conpro;
@Test
public void LoginMethod()throws Throwable {
	conpro = new Properties();
	//load property file
	conpro.load(new FileInputStream("Login.properties"));
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get(conpro.getProperty("url"));
	driver.findElement(By.xpath(conpro.getProperty("objuser"))).sendKeys(conpro.getProperty("username"));
	driver.findElement(By.xpath(conpro.getProperty("objpass"))).sendKeys(conpro.getProperty("password"));
	driver.findElement(By.xpath(conpro.getProperty("objLogin"))).click();
	driver.quit();
}
}
