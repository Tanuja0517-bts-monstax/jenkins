package genericUtilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import WD_JavaUtility.JavaUtility;

public class ListenerImplementation1 implements ITestListener, ISuiteListener {
	public ExtentSparkReporter esreport = null;
	public ExtentReports ereport = null;
	public ExtentTest test = null;
	public JavaUtility ju = new JavaUtility();

	public void onStart(ISuite suite) {
		System.out.println("OnStart of ISL");
		String date = ju.getSystemDate();
		esreport = new ExtentSparkReporter("./Reports/"+suite.getName() + "_" + date + ".html");
		esreport.config().setDocumentTitle("ECom");
		esreport.config().setReportName(suite.getName() + "_" + ju.generateRandomNumber());
		esreport.config().setTheme(Theme.DARK);
		
		// esreport.config().se
		ereport = new ExtentReports();

	}

	public void onFinish(ISuite suite) {
		System.out.println("On finish of suite");
		System.out.println(suite.getParallel());
		ereport.flush();
	}

	public void onStart(ITestContext context) {
		System.out.println("on start of test");
		ereport.attachReporter(esreport);
		ereport.setSystemInfo("OS", "Windows");
		ereport.setSystemInfo("OS Version", "Windows 11");
		ereport.setSystemInfo("Environment", "Testing");
		ereport.setSystemInfo("URL", "asgdhtjykufyjhg");
	}

	public void onFinish(ITestContext context) {
		System.out.println("on finish of test");
		
	}

	public void onTestStart(ITestResult result) {
		System.out.println("On Test Start");
		test = ereport.createTest(result.getName());
		ThreadLocalClass.setExtentTest(test);
	}	

	public void onTestSuccess(ITestResult result) {
		System.out.println("On Test Success");
		ThreadLocalClass.getExtentTest().log(Status.PASS, result.getName() + " test case is passed");
	}

	public void onTestFailure(ITestResult result) {
		TakesScreenshot ts = (TakesScreenshot)ThreadLocalClass.getWebDiver();
		String temp = ts.getScreenshotAs(OutputType.BASE64);
		ThreadLocalClass.getExtentTest().addScreenCaptureFromBase64String(temp, result.getName());
		ThreadLocalClass.getExtentTest().log(Status.FAIL,
				result.getName() + " test case got filed because of the screenshot reason");
		ThreadLocalClass.getExtentTest().log(Status.FAIL, result.getThrowable());
	}

	public void onTestSkipped(ITestResult result) {
		System.out.println("On Test Skipped");
		ThreadLocalClass.getExtentTest().log(Status.SKIP, result.getName() + " test case is skipped");
	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("On Test Failed But Within Success Percentage");
		ThreadLocalClass.getExtentTest().log(Status.FAIL,
				result.getName() + " test case is Failed But Within Success Percentage");
	}

	public void onTestFailedWithTimeout(ITestResult result) {
		System.out.println("On Test Failed With Timeout");
		ThreadLocalClass.getExtentTest().log(Status.FAIL, result.getName() + " test case because of timeout");
		onTestFailure(result);
	}

}
