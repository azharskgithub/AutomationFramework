package testcases;

import org.testng.annotations.Test;

import base.basetest;
import pages.HomePage;

public class TestCase_8 extends basetest {

	/*
	 * 1. Launch browser 2. Navigate to url 'http://automationexercise.com' 3.
	 * Verify that home page is visible successfully 4. Click on 'Products' button
	 * 5. Verify user is navigated to ALL PRODUCTS page successfully 6. The products
	 * list is visible 7. Click on 'View Product' of first product 8. User is landed
	 * to product detail page 9. Verify that detail detail is visible: product name,
	 * category, price, availability, condition, brand
	 */

	// 1. Launch browser

	@Test
	public void homepagetest() {
		HomePage home = new HomePage(driver);
		home.productbutton();
		home.addanyproduts("Sleeveless Dress");
		home.ShowProductInfo();
	}

}
