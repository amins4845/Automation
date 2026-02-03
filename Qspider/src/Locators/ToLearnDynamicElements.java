package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnDynamicElements {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
//		driver.get("https://demowebshop.tricentis.com/");
//		
//		Thread.sleep(2000);
//		
//		driver.findElement(By.xpath("//label[text()='Excellent']/..//input[@type='radio']")).click();
		
		driver.get("https://shoppersstack.com/");
		
		Thread.sleep(2000);
		
		//driver.findelement(By.xpath("//span[text()='US POLO KIDS ']/../..//button[@id='addToCart']")).click();

	}

}
