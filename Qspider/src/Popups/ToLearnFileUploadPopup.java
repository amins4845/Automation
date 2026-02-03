package Popups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnFileUploadPopup {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.naukri.com/registration/createAccount");
		
		driver.findElement(By.xpath("//div[@data-val='exp']")).click();
		
		//input[@type='file'] ---this xpath can be use directly, no need to find new xpath
		
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys("\"C:\\Users\\Amin.shaikh\\Desktop\\Vishal.pdf\"");

	}

}
