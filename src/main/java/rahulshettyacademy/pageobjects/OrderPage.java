package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class OrderPage extends AbstractComponent
{
  WebDriver driver;
  public OrderPage(WebDriver driver)
  {
	  super(driver);
	  this.driver=driver;
	  PageFactory.initElements(driver, this);
  }
  //PageFactory
 // List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
//	Boolean match = cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(productName));
//	Assert.assertTrue(match);
//	driver.findElement(By.cssSelector(".totalRow button")).click();
  @FindBy(css="tr td:nth-child(3)")
  private List<WebElement> productNames;
  
  
  
  public boolean verifyOrderDisplay(String productName)
  {
	  Boolean match = productNames.stream().anyMatch(product-> product.getText().equalsIgnoreCase(productName));
	  return match; 
  }
  

  
  
  
  
  
}
