package Popups;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleAuthentication {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//In URL itself we have to pass username and password following by @ after https
		//Og URL:-"https://the-internet.herokuapp.com/basic_auth"
		
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
	}

}
