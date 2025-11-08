package commonFunction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;

import utils.AppUtil;

public class FunctionLibrary extends AppUtil{
//Method for Login
	public static boolean adminLogin(String user,String pass) throws Throwable {
		driver.get(conpro.getProperty("Url"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement username = driver.findElement(By.xpath(conpro.getProperty("Objuser")));
		username.clear();
		username.sendKeys(user);
		WebElement password = driver.findElement(By.xpath(conpro.getProperty("Objpass")));
		password.clear();
		password.sendKeys(pass);
		driver.findElement(By.xpath(conpro.getProperty("ObjLogin"))).click();
		String Expected = "dashboard";
		String Actual = driver.getCurrentUrl();
		if(Actual.contains(Expected)) {
			driver.findElement(By.xpath(conpro.getProperty("Objlogout"))).click();
			Thread.sleep(1000);
			Reporter.log("Login Success",true);
			return true;
		}
		else 
		{
			String errorMessage = driver.findElement(By.xpath(conpro.getProperty("ObjAlertMessage"))).getText();
			Thread.sleep(2000);
			driver.findElement(By.xpath(conpro.getProperty("ObjOk"))).click();
			Thread.sleep(2000);
			Reporter.log(errorMessage,true);
			return false;
		}
		
	}
}
