package testPackage;

import org.testng.annotations.Test;

import basePackage.BaseClass;
import pagePackage.PageClass;

public class TestClass extends BaseClass {
	@Test
	public void searchTcart() throws InterruptedException {
	PageClass ob=new PageClass(driver);
	ob.search();
	ob.searchField();
	ob.searchbtn("cards");
	ob.selectproduct();
    ob.cart();
	}
}
