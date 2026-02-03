package Locators;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsAssignment2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/");
		
		driver.findElement(By.linkText("Meta AI articles")).click();
		
		Thread.sleep(20000);
		
		Set<String> allwindowid = driver.getWindowHandles();
		
          for (String id:allwindowid) {
			
			driver.switchTo().window(id);
			
			String url = driver.getCurrentUrl();
			
			if (url.equals("https://www.meta.ai/")) {
				
				driver.manage().window().maximize();
		        List<WebElement> img = driver.findElements(By.tagName("img"));
		        System.out.println(img.size());
			}
			
			driver.findElement(By.xpath("//span [text()='Create']")).click();
			driver.findElement(By.linkText("Log in")).click();
				
		}
		

	}

}
