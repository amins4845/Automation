package learn_TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Bewakoof {
	
	@Test
	public void launch() {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.bewakoof.com/");
		Reporter.log("Bewakoof is launched",true);
	}
	
}
