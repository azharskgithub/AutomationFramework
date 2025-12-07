package testcases;

import org.testng.annotations.Test;

import base.basetest;
import pages.HomePage;

public class TestCase_12 extends basetest{
@Test	
	public void VerifyAddProdInCart() {
	
		/*
		 * 1. Launch browser 2. Navigate to url 'http://automationexercise.com' 3.
		 * Verify that home page is visible successfully 4. Click 'Products' button 5.
		 * Hover over first product and click 'Add to cart' 6. Click 'Continue Shopping'
		 * button 7. Hover over second product and click 'Add to cart' 8. Click 'View
		 * Cart' button 9. Verify both products are added to Cart 10. Verify their
		 * prices, quantity and total price
		 */
		
		HomePage home = new  HomePage(driver);
		home.hovertoproductandclick("Sleeveless Dress");
		
		home.hovertoproductandclick("Sleeveless Dress");
	
	
	}

}
