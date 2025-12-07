package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactPage {

	WebDriver driver;
	WebDriverWait wait;

	// ---------- LOCATORS ----------

	
	@FindBy(xpath = "(//h2[@class = 'title text-center'])[1]")
	WebElement getInTouchHeader;
	
	@FindBy(name = "name")
	WebElement cname;
	
	@FindBy(name = "email")
	WebElement cemail;
	
	@FindBy(name = "subject")
	WebElement csubject;
	
	@FindBy(name = "message")
	WebElement cmessage;
	
	

	// ---------- CONSTRUCTOR ----------

	public ContactPage(WebDriver driver,WebDriverWait wait) {
		this.driver = driver;
		this.wait =wait;
		PageFactory.initElements(driver, this);
	}

	// methods

	public void visibleInTouchHeadertext() {
		
		wait.until(ExpectedConditions.visibilityOf(getInTouchHeader));

	}
	
	public void contactusdetail(String name,String email,String subject,String message) {
	
		if(getInTouchHeader.isDisplayed()) {
	        wait.until(ExpectedConditions.visibilityOf(cname));
	        cname.clear();
	        cname.sendKeys(name);

	        wait.until(ExpectedConditions.visibilityOf(cemail));
	        cemail.clear();
	        cemail.sendKeys(email);

	        wait.until(ExpectedConditions.visibilityOf(csubject));
	        csubject.clear();
	        csubject.sendKeys(subject);

	        wait.until(ExpectedConditions.visibilityOf(cmessage));
	        cmessage.clear();
	        cmessage.sendKeys(message);
		}
		

	}
	
	
}

