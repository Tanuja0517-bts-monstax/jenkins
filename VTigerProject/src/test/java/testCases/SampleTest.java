package testCases;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(genericUtilities.ListenerImplementation.class)
public class SampleTest {
	@Test(retryAnalyzer = genericUtilities.RetryanalyserImp.class)
	public void m1() {
		System.out.println("hiiiiiii");
		Assert.fail();
	}
}
