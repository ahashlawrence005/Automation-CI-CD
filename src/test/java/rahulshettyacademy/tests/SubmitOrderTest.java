package rahulshettyacademy.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import static org.testng.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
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
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {
	String productName="ZARA COAT 3";
@Test(dataProvider= "getData",groups= {"Purchase"})	
public void SubmitOrder(HashMap<String,String> input) throws IOException
{
	

	ProductCatalogue productCatalogue = landingpage.loginApplication(input.get("email"),input.get("password"));
	List<WebElement> products= productCatalogue.getProductList();
	productCatalogue.addProductToCart(input.get("product"));
	CartPage cartpage = productCatalogue.goToCartPage();
	boolean match = cartpage.verifyProductDisplay(input.get("product"));
	Assert.assertTrue(match);
	CheckOutPage checkoutpage = cartpage.goToCheckOut();
	checkoutpage.SelectCountry("India");
	ConfirmationPage confirmationpage = checkoutpage.submitOrder();
	String confirmMessage = confirmationpage.getConfirmationMessage();
	AssertJUnit.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
}
@Test(dependsOnMethods= {"SubmitOrder"})
public void OrderHistoryTest()
{
	ProductCatalogue productCatalogue = landingpage.loginApplication("siyoc51841@hazhab.com", "Ireneahash56#");
	OrderPage orderPage = productCatalogue.goToOrdersPage();
	Assert.assertTrue(orderPage.verifyOrderDisplay(productName));
	
}



@DataProvider
public Object[][] getData() throws IOException
{
	List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");
	return new Object[][] {{data.get(0)},{data.get(1)}};
}
}

/*@DataProvider
public Object[][] getData1()
{
	return new Object[][] {{"siyoc51841@hazhab.com","Ireneahash56#","ZARA COAT 3"},{"shetty@gmail.com","Iamking@000","ADIDAS ORIGINAL"}}
}*/
/*HashMap <String,String> map = new HashMap<String,String>();
map.put("email","siyoc51841@hazhab.com");
map.put("password", "Ireneahash56#");
map.put("productName", "ZARA COAT 3");

HashMap <String,String> map1 = new HashMap<String,String>();
map1.put("email","shetty@gmail.com");
map1.put("password", "Iamking@000");
map1.put("productName", "ADIDAS ORIGINAL");*/