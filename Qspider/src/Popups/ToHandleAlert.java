package Popups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleAlert {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.xpath("//input[@id='vote-poll-1']")).click();
		
		//Switching to Alert popup
		
		String text = driver.switchTo().alert().getText();
		System.out.println(text);
		Thread.sleep(2000);
		
		driver.switchTo().alert().accept();
		
		

	}

}
