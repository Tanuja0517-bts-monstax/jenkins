package timepass;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class AhemadTestScriot extends SantoshDoubt{

	@BeforeMethod
	public void abm() {
		System.out.println("abm");
	}
	
	@Test
	public void m1() {
		System.out.println("m1");
	}
}
