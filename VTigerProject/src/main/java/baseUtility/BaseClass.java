package baseUtility;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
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
	public void bm() {
		System.out.println("BM");
	}
	
	@AfterMethod
	public void am() {
		System.out.println("AM");
	}
	
	@AfterClass
	public void ac() {
		System.out.println("AC");
	}
	
	@AfterTest
	public void at() {
		System.out.println("AT");
	}
	
	@AfterSuite
	public void as()  {
		System.out.println("AS");
	}
}
