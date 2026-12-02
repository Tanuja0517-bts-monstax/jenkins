package vtiger;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseUtility.VTigerBaseClass;
import genericUtilities.ThreadLocalClass;

//@Listeners(genericUtilities.ListenerImplementation1.class)
public class CreateOrganization_Test extends VTigerBaseClass{
	@Test(priority = -10,groups="Smoke")
	public void createOrg_Test()  throws IOException{
		
		ThreadLocalClass.getWebDiver().findElement(By.linkText("Organizations")).click();
		ThreadLocalClass.getWebDiver().findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
		ThreadLocalClass.getWebDiver().findElement(By.name("accountname")).sendKeys("ShivSakti_"+ju.generateRandomNumber());
		ThreadLocalClass.getWebDiver().findElement(By.xpath("//input[contains(@title,'Save')]")).click();
		System.out.println("createOrg_Test");
		System.out.println("Byee");
	}
	
	@Test(priority = 2)
	public void createOrgWithPhno_Test () {
		ThreadLocalClass.getWebDiver().findElement(By.linkText("Organizations")).click();
		ThreadLocalClass.getWebDiver().findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
		ThreadLocalClass.getWebDiver().findElement(By.name("accountname")).sendKeys("ShivSakti_"+ju.generateRandomNumber());
		ThreadLocalClass.getWebDiver().findElement(By.id("phone")).sendKeys("9876546301");
		ThreadLocalClass.getWebDiver().findElement(By.xpath("//input[contains(@title,'Save')]")).click();
		System.out.println("createOrgWithPhno_Test");
	}
	
	@Test
	public void createOrgWithIndustyType_Test() {
		Assert.fail();
	}
}
