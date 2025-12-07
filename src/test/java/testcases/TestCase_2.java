package testcases;

import org.testng.annotations.Test;

import base.basetest;
import pages.Signuppage;

public class TestCase_2 extends basetest{

	@Test
	public void verifylogin1(){
		
		Signuppage spage = new  Signuppage(driver);
		
		spage.gotologinpage();
		
		spage.enterloginmail("azharshaikh.tengg@gmail.com");
		
		spage.enterloginpass("azhar@123");
		
		spage.clickonloginbutton();
		
		
		
	}
}
