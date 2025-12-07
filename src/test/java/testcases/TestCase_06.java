package testcases;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import base.basetest;
import pages.ContactPage;
import pages.HomePage;

public class TestCase_06 extends basetest {
	@Test
	public void verifycontactus(){
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
		 
		HomePage home = new  HomePage(driver);
		home.clickcontactus();
		
		
		ContactPage contact = new ContactPage(driver, wait);
		contact.contactusdetail("Azhar", "azhar@mail.com", "Test subject", "Hello from automation");

		
	}

}
