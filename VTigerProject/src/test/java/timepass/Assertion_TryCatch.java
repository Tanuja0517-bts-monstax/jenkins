package timepass;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertion_TryCatch {
	@Test
	public void exceptionMethod() {
		try {
			System.out.println("Hii");
			System.out.println("Hii");
			System.out.println("Hii");
			//System.out.println(1/0);
			Assert.fail();
		} catch(Exception e) {
			System.out.println("Hello");
		}
		System.out.println("Byeee");
		System.out.println("Hii");
	}
}
