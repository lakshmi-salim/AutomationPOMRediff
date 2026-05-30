package redifftestpkg;

import org.testng.annotations.Test;

import rediffbasepkg.RediffBaseClass;
import rediffpagepkg.RediffPageClass;

public class RediffTestClass extends RediffBaseClass {

	@Test
	public void rediffRegPageTest() throws InterruptedException
	{
		RediffPageClass obj = new RediffPageClass(driver);
		
		obj.checkAvailID("Lakshmi P S", "lakszz1234");
		obj.pswdCheck("123ABCdef", "123ABCdef");
		obj.selectDOB(13, "JAN", "1996");
		obj.selectGender();
		obj.selectCountryCity("India", "Cochin");
		obj.recoveryMail("lakshmips@gmail.com");
		obj.mobileNum("9876543210");
		obj.scrollPage();
		obj.captcha("LKCY");
		obj.createAcc();
	}
	
	
	
	
}
