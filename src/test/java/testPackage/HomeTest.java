package testPackage;

import org.testng.Assert;
import org.testng.annotations.Test;

import basePackage.BaseClass;
import pagePackage.HomePage;

public class HomeTest extends BaseClass {

    @Test
    public void verifyHomePageTitle() {
        HomePage home = new HomePage(driver);
        String title = home.getPageTitle();
        System.out.println("Page Title: " + title);
        Assert.assertTrue(title.contains("Nestasia"));
    }

    @Test
    public void verifyHomePageUrl() {
        HomePage home = new HomePage(driver);
        String url = home.getPageUrl();
        System.out.println("Page URL: " + url);
        Assert.assertTrue(url.contains("nestasia"));
    }

    @Test
    public void verifyHomePageLogo() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isLogoDisplayed(), "Logo is not displayed");
    }
    @Test
    public void searchbox () {
    	 HomePage home = new HomePage(driver);
	        Assert.assertTrue(home.isSearchDisplayed(), "search box is not displayed");
	    }
    @Test
    public void testScrollDown() {
    	HomePage home=new HomePage(driver);
         home.scrollDown();
       
}

		
	}
    


