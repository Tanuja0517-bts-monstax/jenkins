package genericUtilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryanalyserImp implements IRetryAnalyzer {
	int num=0;
	int limit = 10;
	@Override
	public boolean retry(ITestResult result) {
		while(num<limit) {
			num++;
			return true;
		}
		return false;
	}
}
