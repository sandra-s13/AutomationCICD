package letsShop.tests;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;


import letsShop.TestComponents.Retry;

import letsShop.TestComponents.BaseTest;
import letsShop.pageObjects.CartPage;
import letsShop.pageObjects.CheckoutPage;
import letsShop.pageObjects.ConfirmationPage;
import letsShop.pageObjects.ProductCatalogue;

public class ErrorValidations extends BaseTest{

	@Test (groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	
	public void LoginErrorValidation() throws IOException, InterruptedException
	{
		
		//String productName ="ZARA COAT 3";
		landingPage.loginApplication("san138@gmail.com", "San@l0");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
		
	}
	
	@Test 
	public void ProductErrorValidation() throws IOException, InterruptedException
	{
		
		String productName ="ZARA COAT 3";
		ProductCatalogue productCatalogue =landingPage.loginApplication("sandra138@gmail.com", "San@gmail0");
		
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage= productCatalogue.goToCartPage();
		
		Boolean match = cartPage.VerifyProductDisplaye("ZARA COAT 33");		
		Assert.assertFalse(match);
		
		
				
		
	}
}
