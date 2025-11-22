package SeleniumDesign.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumDesign.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {

	WebDriver driver;
	
		
//	WebElement userEmail  =driver.findElement(By.id("userEmail"));
	
	//pagefactory (reduce coding)
	
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver =driver;
		PageFactory.initElements(driver, this);
	}


	//@FindBy(xpath="//div[@class='cartSection']/h3")
	//List<WebElement> cartProducts;
	
	@FindBy(css=".cartSection h3")
	List<WebElement> cartProducts;
	
	@FindBy(css=".totalRow button")
	WebElement checkoutEle;
	
	//(//button[@type='button'])[2]
    public Boolean VerifyProductDisplay(String productName) {
   
    	 //checking in products in carts contains zara
    	 Boolean match = cartProducts.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));
    	// Assert.assertTrue(match);
    	 return match;
    	
    }
     
    public CheckoutPage GotoCheckout()
    {
    	checkoutEle.click();
    	CheckoutPage checkoutpage = new CheckoutPage(driver);
    	return checkoutpage;
    }
	
	 
	
	
}
