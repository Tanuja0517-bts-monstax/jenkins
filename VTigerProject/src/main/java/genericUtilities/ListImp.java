package genericUtilities;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListImp implements ITestListener, ISuiteListener {

	@Override
	public void onStart(ISuite suite) {
		System.out.println("Onstart isuite:"+suite.getName());
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("OnFinish isuite");
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("OnTeststart ITL:"+result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Ontestsuccess ITL");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("OntestFailure ITL");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("OntestSkipped ITL");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("onTestFailedButWithinSuccessPercentage ITL");
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		System.out.println("onTestFailedWithTimeout ITL");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("onstart ITL:"+context.getName());
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("onfinish ITL");
	}

}
