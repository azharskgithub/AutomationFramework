package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Signuppage {

	WebDriver driver;

	// ---------- LOCATORS ----------

	@FindBy(xpath = "//input[@data-qa='signup-name']")
	WebElement signupNameInput;

	@FindBy(xpath = "//input[@data-qa='signup-email']")
	WebElement signupEmailInput;

	@FindBy(xpath = "//button[@data-qa='signup-button']")
	WebElement signupButton;

	// After clicking signup button → new form fields

	@FindBy(id = "id_gender1")
	WebElement mrTitle;

	@FindBy(id = "name")
	WebElement nameInput;

	@FindBy(id = "password")
	WebElement passwordInput;

	@FindBy(id = "days")
	WebElement daysDropdown;

	@FindBy(id = "months")
	WebElement monthsDropdown;

	@FindBy(id = "years")
	WebElement yearsDropdown;

	@FindBy(id = "newsletter")
	WebElement newsletterCheckbox;

	@FindBy(id = "optin")
	WebElement offersCheckbox;

	// Address details
	@FindBy(id = "first_name")
	WebElement firstName;

	@FindBy(id = "last_name")
	WebElement lastName;

	@FindBy(id = "company")
	WebElement company;

	@FindBy(id = "address1")
	WebElement address1;

	@FindBy(id = "country")
	WebElement countryDropdown;

	@FindBy(id = "state")
	WebElement state;

	@FindBy(id = "city")
	WebElement city;

	@FindBy(id = "zipcode")
	WebElement zipCode;

	@FindBy(id = "mobile_number")
	WebElement mobileNumber;

	@FindBy(xpath = "//button[@data-qa='create-account']")
	WebElement createAccountButton;

	@FindBy(xpath = "//b[contains(text(),'Account Created!')]")
	WebElement accountCreatedText;
	
	@FindBy(xpath ="//a[text()=' Signup / Login']")
	WebElement loginpagelink;
	
	@FindBy(xpath = "//input[@data-qa= 'login-email']")
	WebElement loginmail;
	
	@FindBy(xpath = "//input[@data-qa= 'login-password']")
	WebElement loginpass;
	
	@FindBy(xpath = "//button[@data-qa= 'login-button']")
	WebElement loginbutton;
	
	

	// ---------- CONSTRUCTOR ----------

	public Signuppage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//home---login page 
	public void gotologinpage() {
		loginpagelink.click();
	}	
	//login credentials
	public void enterloginmail(String mail) {
		loginmail.sendKeys(mail);
	}
	
	public void enterloginpass(String pass) {
		loginpass.sendKeys(pass);
	}
	
	public void clickonloginbutton() {
		loginbutton.click();
		
	String loggedUser = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]")).getText();
	System.out.println(loggedUser);
	}	
	
	
	// methods

	public void entersignupname(String signupname) {
		signupNameInput.sendKeys(signupname);
	}

	public void entersignupemail(String signupEmail) {
		signupEmailInput.sendKeys(signupEmail);
	}

	public void clicksignupbutton() {
		signupButton.click();
		

	}
	
	public void selectTitleMr() {
	    mrTitle.click();
	}

	public void entername(String name) {
		nameInput.sendKeys(name);
	}

	public void enterpassword(String password) {
		passwordInput.sendKeys(password);
	}

	public void selectday(String dayvalue) {
		Select days = new Select(daysDropdown);
		days.selectByValue(dayvalue);

	}

	public void selectmonths(String monthsvalue) {
		Select months = new Select(monthsDropdown);
		months.selectByValue(monthsvalue);

	}

	public void selectyear(String yearvalue) {
		Select year = new Select(yearsDropdown);
		year.selectByValue(yearvalue);

	}

	public void newsletterCheckbox() {
		newsletterCheckbox.click();
	}

	public void offersCheckbox() {
		offersCheckbox.click();
	}

	// fill forms method
	public void filladdressform() {
		firstName.sendKeys("abc");
		lastName.sendKeys("abcs");
		company.sendKeys("milestone");
		address1.sendKeys("thmk6645");
		state.sendKeys("maharahstra");
		city.sendKeys("mumbai");
		zipCode.sendKeys("245488");
		mobileNumber.sendKeys("654645464");

	}

	public void selectcountry(String countryvaluetext) {
		Select country = new Select(countryDropdown);
		country.selectByVisibleText(countryvaluetext);

	}

	public void createAccountButton() {
		createAccountButton.click();
	}

}
