package POM;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class AvoidStaleElemetException {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		//Creating object of loginpage(POM) to access in this class
		
		LoginPage lp=new LoginPage(driver); 
		
		lp.getSearchitems().sendKeys("mobiles",Keys.ENTER);
		lp.getSearchitems().sendKeys("shoes");

	}

}
