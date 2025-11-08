package driverFactory;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import commonFunction.FunctionLibrary;
import utils.AppUtil;
import utils.ExcelFileUtil;

public class AppTest extends AppUtil{ // to access pre-conditions and post-conditions
String inputPath = "./DataTables/LoginTestData.xlsx";
String outputPath = "./DataTables/DataDrivenresults.xlsx";
String TCSheet = "Logindata";
ExtentReports reports;
ExtentTest logger;
@Test
public void startTest() throws Throwable {
	//Generate Extent reports into target folder
	reports = new ExtentReports("./target/ExtentReports/login.html");
	//create reference obj for ExcelFileutil class
	ExcelFileUtil xl = new ExcelFileUtil(inputPath);
	//count no of rows in login sheet
	int rc = xl.rowCount(TCSheet);
	Reporter.log("No of Rows are "+rc,true);
	for(int i=1;i<=rc;i++) {
		//Start test case here
		logger = reports.startTest("Validate Login Test");
		logger.assignAuthor("Lakshmi");
		//read userName and password cell from TcSheet
		String username = xl.getCellData(TCSheet, i, 0);
		String password = xl.getCellData(TCSheet, i, 1);
		logger.log(LogStatus.INFO,username+"====="+password);
		//call AdminLogin method from functionLibrary class
		Boolean res = FunctionLibrary.adminLogin(username,password);
		if(res) {
			//if res is true write as pass into status cell
			xl.setCelldata(TCSheet, i, 2,"Pass",outputPath);
			logger.log(LogStatus.PASS,"Valid username and Password");
		}else {
			//if res is fail write as Fail into status cell
			xl.setCelldata(TCSheet, i, 2,"Fail",outputPath);
			logger.log(LogStatus.FAIL, "Invalid username and Password");
			//store screenShot into one variable
			File screen = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(screen, new File("./target/Screenshot/"+i+"  "+"loginpage.png"));
		}
		reports.endTest(logger);
		reports.flush();
	}
}
}
