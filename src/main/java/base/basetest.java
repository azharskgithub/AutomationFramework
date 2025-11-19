package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class basetest {
	
	public WebDriver driver;
	@BeforeMethod
	public void openbrowser() {
		driver = new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		
		
		
	}
	//@AfterMethod
	//public void Closebrowser() {
	//	driver.quit();
	//}

}
