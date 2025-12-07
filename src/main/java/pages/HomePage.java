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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	WebDriver driver;

	// ---------- LOCATORS ----------

	@FindBy(xpath = "//i[@class='material-icons card_travel']")
	WebElement ProductButton;

	@FindBy(xpath = "//div[@class= 'features_items']/div[@class = 'col-sm-4']")
	List<WebElement> productlist;
	
	@FindBy(xpath = "//div[@class = 'product-information']")
	WebElement Productinformation;
	
	@FindBy(xpath = "//div[@class= 'features_items']/div[@class = 'col-sm-4']")
	List<WebElement> producthoverlist;
	
	@FindBy(xpath = "(//a[@class='btn btn-default add-to-cart'])[1]")
	WebElement addtocart;
	
	@FindBy(xpath = "//a[contains(@href,'contact_us')]")  
	WebElement contactusbutton;
	
	
	

	// ---------- CONSTRUCTOR ----------

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// methods

	public void productbutton() {
		ProductButton.click();
	}

	public void addanyproduts(String productname) {

		int i = productlist.size();

		System.out.println("product list " + i);

		for (WebElement p : productlist) {
			String textproductname = p.findElement(By.tagName("p")).getText();
			if (textproductname.equalsIgnoreCase(productname)) {
				p.findElement(By.xpath(".//a[contains(text(),'View Product')]")).click();
				break;
			}

		}
	}
	public void ShowProductInfo() {
		String Productname =Productinformation.findElement(By.tagName("h2")).getText();
		String Productcategory=Productinformation.findElement(By.xpath("./p[1]")).getText();
		String Productprice=Productinformation.findElement(By.tagName("span")).getText();
		String ProductAvailability=Productinformation.findElement(By.xpath("./p[2]")).getText();
		String ProductCondition=Productinformation.findElement(By.xpath("./p[3]")).getText();
		String ProductBrand=Productinformation.findElement(By.xpath("./p[4]")).getText();
		
		System.out.println("Product Name : " + Productname);
		System.out.println("category : " + Productcategory);
		System.out.println("price : " + Productprice);
		System.out.println("Availability : " + ProductAvailability);
		System.out.println("Condition : " + ProductCondition);
		System.out.println("Brand: " + ProductBrand);
	}
	
	public void hovertoproductandclick(String productname) {

		for(WebElement h : producthoverlist) {
			String hoverprodtext = h.findElement(By.tagName("p")).getText();
			if(hoverprodtext.equalsIgnoreCase(productname)){
				Actions act = new Actions(driver);
				act.moveToElement(h).pause(Duration.ofMillis(2000)).perform();
				h.findElement(By.xpath(".//a[contains(text(),'Add to cart')]")).click();
				break;
				
			}
			
		}
	}
	
	public void clickcontactus() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

	    // 1. wait until contact us link is present
	    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(@href,'contact_us')]")));

	    // 2. wait until clickable
	    wait.until(ExpectedConditions.elementToBeClickable(contactusbutton));

	    contactusbutton.click();
	}

		
}
	
	
	

