package rahulsheetyacademy.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.BaseTest;

public class SubmitOrderTest extends BaseTest {
	String productName = "ZARA COAT 3";	

	@Test(dataProvider="getData", groups = {"Purchase"})
	public void submitOrder(HashMap<String, String> input) throws IOException {
		
		
		ProductCatalogue ProductCatalogue = landingpage.loginApplication(input.get("email"), input.get("password"));	
		
		List<WebElement> products = ProductCatalogue.getProductList();
			ProductCatalogue.addToCart(input.get("product"));
		CartPage cartPage = ProductCatalogue.goToCartPage();
		
		Boolean  match =  cartPage.VerifyProductDisplay(input.get("product"));
						
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("India");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String textonconfirm = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(textonconfirm.equalsIgnoreCase("THANK YOU FOR THE ORDER."));
		
	}
	@Test(dependsOnMethods= {"submitOrder"})
	public void orderHistory() {
		
	ProductCatalogue ProductCatalogue = landingpage.loginApplication("harishmenaganti@gmail.com", "Hari@123");
	OrderPage orderPage = ProductCatalogue.goToOrdersPage();
	Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
	}
	
	@DataProvider
	public Object[][] getData() throws IOException {

//		
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\main\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");
		return new Object [][] {{data.get(0)}, {data.get(1)}};
	}
	
//	HashMap<String, String> map = new HashMap<String, String>();
//	map.put("email", "harishmenaganti@gmail.com");
//	map.put("password", "Hari@123");
//	map.put("product", "ZARA COAT 3");
//	
//	HashMap<String, String> map1 = new HashMap<String, String>();
//	map1.put("email", "anshika@gmail.com");
//	map1.put("password", "Iamking@000");
//	map1.put("product", "ADIDAS ORIGINAL");
	
}
// completed 207th video