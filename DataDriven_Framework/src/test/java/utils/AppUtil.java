package utils;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class AppUtil {
public static WebDriver driver;
public static Properties conpro;
@BeforeTest
public static void setup() throws Throwable {
	conpro = new Properties();
	//load Property file
	conpro.load(new FileInputStream("./Propertyfiles/Environment.properties"));
	if(conpro.getProperty("Browser").equalsIgnoreCase("Chrome")) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	else if(conpro.getProperty("Browser").equalsIgnoreCase("firefox")) {
		driver = new FirefoxDriver();
	}
	else 
	{
		try {
			throw new IllegalArgumentException("Browser value is Not Maching");
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
	}
}
@AfterTest
public static void tearDown() {
	driver.quit();
}
}
