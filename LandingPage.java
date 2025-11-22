package SeleniumDesign.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumDesign.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {

	WebDriver driver;
	ProductCatalogue productcatalogue;
	
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver =driver;
		PageFactory.initElements(driver, this);
	}
	
	
//	WebElement userEmail  =driver.findElement(By.id("userEmail"));
	
	//pagefactory (reduce coding)
	
	@FindBy(id="userEmail")
	WebElement userEmail;
	

	@FindBy(id="userPassword")
	WebElement passwordEle;
	
	@FindBy(css=".login-btn")
	WebElement submit;
	
	@FindBy(css="div[aria-label='Incorrect email or password.']")
	WebElement errorMessage;
	
	public ProductCatalogue loginApplication(String email,String password)
	{
		userEmail.sendKeys(email);
		passwordEle.sendKeys(password);
		submit.click();
		 productcatalogue = new ProductCatalogue(driver);
		return productcatalogue;
		
		
	}
	public String errorMessage()
	{
		waitForWebElementToAppear(errorMessage);
		errorMessage.getText();
		return errorMessage.getText();
	}
	
	public void Goto()
	{
		driver.get("https://rahulshettyacademy.com/client/");
		driver.manage().window().fullscreen();
	}
	
	
}
