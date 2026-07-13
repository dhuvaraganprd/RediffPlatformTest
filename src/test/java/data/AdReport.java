package data;


import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class AdReport implements ITestListener{
	ExtentTest test;
	ExtentReports report;
	ExtentSparkReporter ui;
	ITestListener p;
	public void onStart(ITestContext context) {
	    // not implemented
		
		ui=new ExtentSparkReporter(System.getProperty("user.dir")+"/logs/reports.html");
		ui.config().setDocumentTitle("RediffTest");
		ui.config().setTheme(Theme.STANDARD);
		report=new ExtentReports();
		report.attachReporter(ui);
		report.setSystemInfo("Name", "RD");
		
		
	  }
	public void onTestSuccess(ITestResult result) {
	    // not implemented
		test=report.createTest(result.getName());
		test.log(Status.PASS,"passed");
	  }
	public void onFinish(ITestContext context) {
	    // not implemented
		report.flush();
	  }
}
