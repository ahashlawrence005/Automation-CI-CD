package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent 
{
  WebDriver driver;
  public LandingPage(WebDriver driver)
  {
	  super(driver);
	  this.driver=driver;
	  PageFactory.initElements(driver, this);
  }
  //WebElement userEmail= driver.findElement(By.id("userEmail")); 
  //PageFactory
  @FindBy(id="userEmail")
  WebElement userEmail;
  
  @FindBy(id="userPassword")
  WebElement password;
  
  @FindBy(id="login")
  WebElement submit;
  
  @FindBy(css="[class*='flyInOut']")
  WebElement errorMessage;
  
  public ProductCatalogue loginApplication(String email,String Password)
  {
	userEmail.sendKeys(email);
	password.sendKeys(Password);
	submit.click();
	ProductCatalogue productCatalogue = new ProductCatalogue(driver);
	return productCatalogue;
	
  }
  
  public void goTo()
  {
	driver.get("https://rahulshettyacademy.com/client");  
  }
   
  public String getErrorMessage()
  {
	  waitforWebElementtoAppear(errorMessage);
	  return errorMessage.getText();
  }
  
}
