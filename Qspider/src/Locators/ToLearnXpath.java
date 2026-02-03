package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnXpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		//Xpath by Attribute
		
//		driver.findElement(By.xpath("//input[@value='Search']")).click();
		
		//Xpath By TEXT ()function
		
//		driver.findElement(By.xpath("//a[text()='Register']")).click();
		
		//Xpath By Contains ()
		
//		driver.findElement(By.xpath("//input[contains(@value,'Search ')]")).click();
		
		//Xpath by Contains using text ()
		
		driver.findElement(By.xpath("//div[contains(text(),'Tricentis Demo Web Shop')]")).click();
	}

}
