package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//Decalring the webelements for entire page at a time by using @findby
	
	@FindBy(id="Email")
	private WebElement emailtextfield;
	
	@FindBy(id="Password")
	private WebElement passwordtextfield;
	

	@FindBy (xpath="//input [@value='Log in']")
	private WebElement Loginbutton;
	
	@FindBy (id="small-searchterms")
	private WebElement searchitems;
	
	@FindBy (xpath="//a [text()='Log in']")
	private WebElement LoginLink;
	
	//Initializing the webelements with the help of constructor (Ctrl+space to generate auto constructor)
	
	public LoginPage(WebDriver driver) { //after importing constructor pass webdriver driver
		
		PageFactory.initElements(driver, this);
		
	}
	
	//Calling the getter methods ( source-->generate getters and setters--->select getters-->generate
	
	public WebElement getEmailtextfield() {
		return emailtextfield;
	}

	public WebElement getPasswordtextfield() {
		return passwordtextfield;
	}

	public WebElement getLoginbutton() {
		return Loginbutton;
	}

	public WebElement getSearchitems() {
		return searchitems;
	}

	public WebElement getLoginLink() {
		return LoginLink;
	}

	
	

}
