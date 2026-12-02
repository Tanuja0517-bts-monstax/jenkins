package testCases;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseUtility.BaseClass;

@Listeners(genericUtilities.ListImp.class)
public class TestScriptt extends BaseClass{
	@Test
	public void m1() {
		System.out.println("Hiiiiii");
	}
	
	@Test
	public void m2() {
		System.out.println("Byeee");
	}
}
