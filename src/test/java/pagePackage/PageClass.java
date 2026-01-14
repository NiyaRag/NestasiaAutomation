package pagePackage;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PageClass {

	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath="//*[@stroke-width='1.5']")
      WebElement searchicon;
	
@FindBy(xpath="//input[@id='header_search']")
WebElement searchfield;

@FindBy(xpath="(//h3)[3]")
WebElement products;

@FindBy(xpath="//button[@name='add']")
WebElement addToCart;
	
	public PageClass(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
	public void search() {
		wait.until(ExpectedConditions.elementToBeClickable(searchicon)).click();
	
	}
	
	public void searchField() throws InterruptedException {
		Thread.sleep(2000);
		searchfield.click();
		 	
	}
	public void searchbtn(String product) {
wait.until(ExpectedConditions.visibilityOf(searchfield)).sendKeys(product+Keys.ENTER);
	}
	
	public void selectproduct() throws InterruptedException {
		Thread.sleep(2000);
		products.click();
	}
	
	public void cart() {
		addToCart.click();
	}
}
