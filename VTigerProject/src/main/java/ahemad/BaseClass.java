package ahemad;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	@BeforeSuite
	public void bs() {
		System.out.println("BS");
	}
	
	@BeforeTest
	public void bt() {
		System.out.println("BT");
	}
	
	@BeforeClass
	public void bc() {
		System.out.println("BC");
	}
	
	@BeforeMethod
	public void ibm() {
		System.out.println("ibm");
	}
}
