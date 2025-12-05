package letsShop.tests;

import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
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

import java.util.HashMap;
import java.util.List;

import io.github.bonigarcia.wdm.WebDriverManager;
import letsShop.TestComponents.BaseTest;
import letsShop.pageObjects.CartPage;
import letsShop.pageObjects.CheckoutPage;
import letsShop.pageObjects.ConfirmationPage;
import letsShop.pageObjects.LandingPage;
import letsShop.pageObjects.OrderPage;
import letsShop.pageObjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {
	String productName = "ZARA COAT 3";

	@Test(dataProvider="getData",groups= {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException {

		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();

		Boolean match = cartPage.VerifyProductDisplaye(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		WebElement element = driver.findElement(By.cssSelector(".action__submit"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}
	
	 //to verify zara coat 3 is displaying in orders
	 
	 @Test(dependsOnMethods = {"submitOrder"}) public void OrderHistoryTest() {
	 
	 ProductCatalogue productCatalogue=landingPage.loginApplication("san138@gmail.com", "San@gmail0"); 
	 OrderPage orderPage = productCatalogue.goToOrdersPage();
	 Assert.assertTrue(orderPage.VerifyOrderDisplaye(productName)); }
	 
	 
	 //extent reports
	@DataProvider
	public Object[][] getData() throws IOException {
		
		
		
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\letsShop\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
		
	}
	 
	/*
	 * @DataProvider public Object[][] getData() {
	 * 
	 * return new Object[][]
	 * {{"san138@gmail.com","San@gmail0","ZARA COAT 3"},{"san139@gmail.com",
	 * "San139@gmail0","ADIDAS ORIGINAL"}};
	 * 
	 * }
	 */
	/*
	 * HashMap<String,String> map = new HashMap<String,String>(); map.put("email",
	 * "san138@gmail.com"); map.put("password", "San@gmail0"); map.put("product",
	 * "ZARA COAT 3");
	 * 
	 * HashMap<String,String> map1 = new HashMap<String,String>(); map1.put("email",
	 * "san139@gmail.com"); map1.put("password", "San139@gmail0");
	 * map1.put("product", "ADIDAS ORIGINAL");
	 */
}

	
