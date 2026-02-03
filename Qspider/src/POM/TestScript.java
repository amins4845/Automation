package POM;

import java.awt.RenderingHints.Key;
import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestScript {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		LoginPage lp=new LoginPage(driver);
		
	    lp.getLoginLink().click();
	    lp.getEmailtextfield().sendKeys("amins@gmail.com",Keys.ENTER);
	    Thread.sleep(2000);
	    lp.getPasswordtextfield().sendKeys("123@",Keys.ENTER);
	    Thread.sleep(2000);
	    lp.getLoginbutton().click();

	}

}
