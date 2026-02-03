package learn_TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.*;
import org.testng.annotations.*;

public class TolearnHardAssert {
	
	@Test
	
	public void verifymessage() {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//button[@id='loginbutton']")).click();
		WebElement result = driver.findElement(By.xpath("//div[contains(text(),'connected')]"));
		result.isDisplayed();
		
		Assert.assertTrue(result.isDisplayed());
		
		driver.quit();
			
	}

}
