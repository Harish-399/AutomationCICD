package rahulsheetyacademy.tests;

import java.time.Duration;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StatndAloneTest {

	public static void main(String[] args) {

		String productName = "ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		LandingPage landingpage = new LandingPage(driver);
		landingpage.goTo();
		landingpage.loginApplication("harishmenaganti@gmail.com", "Hari@123");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));

		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod = products.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst()
				.orElse(null);
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();

		// ng -animating
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		List<WebElement> productsAdded = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match = productsAdded.stream()
				.anyMatch(productsAdd -> productsAdd.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
		WebElement checkoutBtn	= wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[normalize-space()='Checkout']")));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", checkoutBtn);
					
		js.executeScript("arguments[0].click();", checkoutBtn);

				
		driver.findElement(By.cssSelector(".action__submit")).click();
		
		String textonconfirm = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(textonconfirm.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		driver.close();
				// completed 165th video
		
	}
	
}
