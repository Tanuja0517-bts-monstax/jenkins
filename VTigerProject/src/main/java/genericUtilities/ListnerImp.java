package genericUtilities;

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

public class ListnerImp implements ITestListener,ISuiteListener{
	public ExtentSparkReporter esreport=null;
	public ExtentReports ereport=null;
	public static ExtentTest test=null;
	public JavaUtility ju=new JavaUtility();

	@Override
	public void onStart(ISuite suite) {
		String date=ju.getSystemDate();
		esreport= new ExtentSparkReporter("./Reports/"+suite.getName()+"_"+date+".html");
		esreport.config().setDocumentTitle("ECom");
		esreport.config().setTheme(Theme.DARK);
		esreport.config().setReportName("Report"+"_"+ju.generateRandomNumber());
		ereport= new ExtentReports();
	}

	@Override
	public void onFinish(ISuite suite) {
		// TODO Auto-generated method stub
		ISuiteListener.super.onFinish(suite);
	}

	@Override
	public void onTestStart(ITestResult result) {
		 System.out.println("On Test Start");
		    test=ereport.createTest(result.getName());

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("onTestSuccess");
		test.log(Status.PASS, "onTestSuccess");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("onTestFailure");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		test.log(Status.FAIL,"onTestFailedButWithinSuccessPercentage");
		System.out.println("onTestFailedButWithinSuccessPercentage");
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
	System.out.println("contect:"+context);
		
		System.out.println("on start of test");
		ereport.attachReporter(esreport);
		ereport.setSystemInfo("OS", "Windows");
		ereport.setSystemInfo("OS Version", "Windows 11");
		ereport.setSystemInfo("Environment", "Testing");
		ereport.setSystemInfo("URL", "asgdhtjykufyjhg");
	}

	@Override
	public void onFinish(ITestContext context) {
		   ereport.flush();
	}

}
