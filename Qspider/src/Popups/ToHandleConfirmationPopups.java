package Popups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleConfirmationPopups {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.demo.guru99.com/test/delete_customer.php");
		driver.findElement(By.xpath("//input[@value='Submit']")).click();
		
		Thread.sleep(2000);
		
		driver.switchTo().alert().dismiss();
		

	}

}
