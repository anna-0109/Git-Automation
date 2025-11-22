package SeleniumDesign.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import SeleniumDesign.AbstractComponents.AbstractComponent;

public class ConfirmationPage extends AbstractComponent {

	WebDriver driver;
	
		public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
	
	}
		@FindBy(css=".hero-primary")
		WebElement conMessage;
		
		public String verifyConfirmationMessage()
		{
			return conMessage.getText();
			
		}
		
	
}
