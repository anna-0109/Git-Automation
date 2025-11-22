package SeleniumDesign.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import SeleniumDesign.AbstractComponents.AbstractComponent;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrderPage extends AbstractComponent {

	WebDriver driver;
	public OrderPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}


	
	@FindBy(xpath="//tr/td[2]")
	List<WebElement> orderProducts;
	
    public Boolean VerifyOrderDisplay(String productName) {
   
    	
    	Boolean match = orderProducts.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));
         //Assert.assertTrue(match);
    	 return match;
    	
    }
    

}
