package testcases;

import org.testng.annotations.Test;

import base.basetest;
import pages.Signuppage;


public class basicsignuptest extends basetest {
	@Test
	public void verifyusersignup() {
		
		Signuppage signup =new Signuppage(driver);
		
		signup.gotologinpage();
		signup.entersignupname("Azhar shaikh");
		signup.entersignupemail("abc@gmail.com");
		signup.clicksignupbutton();
		
		//Test Case 13: Verify Product quantity in Cart
		
		
		
		
		
	}
}
