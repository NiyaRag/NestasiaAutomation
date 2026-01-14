package pagePackage;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
		WebDriver driver;

	@FindBy(xpath="//img[@alt='logo']")
	WebElement logo;

	@FindBy(xpath="//*[@stroke-width='1.5']")
	WebElement searchicon;

	    // 🔹 Constructor
	    public HomePage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // 🔹 Verify logo
	    public boolean isLogoDisplayed() {
	        return logo.isDisplayed();
	    }

	    // 🔹 Get page title
	    public String getPageTitle() {
	        return driver.getTitle();
	    }

	    // 🔹 Get current URL
	    public String getPageUrl() {
	        return driver.getCurrentUrl();
	    }

		public boolean isSearchDisplayed() {
			return searchicon.isDisplayed();
		}
		public void scrollDown() {
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("window.scrollBy(0, 1000)");
	    }
	}

