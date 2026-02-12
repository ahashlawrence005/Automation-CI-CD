package rahulshettyacademy.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {

@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)	
public void LoginErrorValidations() throws IOException
{
	ProductCatalogue productCatalogue = landingpage.loginApplication("siyoc51841@hazhab.com", "ahash");
	Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());
	
}
@Test
public void ProductErrorValidations()
{
    String productName="ZARA COAT 3";
	ProductCatalogue productCatalogue = landingpage.loginApplication("siyoc51841@hazhab.com", "Ireneahash56#");
	List<WebElement> products= productCatalogue.getProductList();
	productCatalogue.addProductToCart(productName);
	CartPage cartpage = productCatalogue.goToCartPage();
	boolean match = cartpage.verifyProductDisplay("ZARA COAT 33");
	Assert.assertFalse(match);
}
}
