package rahulsheetyacademy.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;

public class ErrorValidation extends BaseTest {
	

	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException {
		
		String productName = "ZARA COAT 3";	
		ProductCatalogue ProductCatalogue = landingpage.loginApplication("harishmenaganti@gmail.com", "Hari@123000");
		Assert.assertEquals("Incorrect email passworddddd.", landingpage.getErrorMessage());
	
		
	}
	
	@Test
	public void ProductErrorValidation() throws IOException {
		
		String productName = "ZARA COAT 3";	
		ProductCatalogue ProductCatalogue = landingpage.loginApplication("harishmenaganti@gmail.com", "Hari@123");	
		
		List<WebElement> products = ProductCatalogue.getProductList();
			ProductCatalogue.addToCart(productName);
		CartPage cartPage = ProductCatalogue.goToCartPage();
		
		Boolean  match =  cartPage.VerifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
		
		
	}

}
// completed 167th video