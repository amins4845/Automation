package learn_TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;



public class ToLearnDataProvider {
	
	@DataProvider
	public String[][] datasender(){
		
		String[][] data= {{"standard_user","secret_sauce"},{"locked_out_user","secret_sauce"},
							{"problem_user","secret_sauce"},{"performance_glitch_user","secret_sauce"},
							{"error_user","secret_sauce"},{"visual_user","secret_sauce"}};
	return data;
}

	@Test (dataProvider="datasender")
    public void Login (String[] cred) {  //cred= login credentials
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys(cred[0]);
		driver.findElement(By.id("password")).sendKeys(cred[1]);
	}
	}