package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VtigerCRMAssignmentForClearMethod {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demo.vtiger.com/vtigercrm/");
		
		WebElement user = driver.findElement(By.xpath("//input[@id=\"username\"]"));
		
        Thread.sleep(2000);
        
		user.clear();
		user.sendKeys("Selenium");
		
		WebElement Password = driver.findElement(By.xpath("//input[@id=\"password\"]"));
		
		 Thread.sleep(2000);
	        
		Password.clear();
		Password.sendKeys("Test@123");
		
		driver.findElement(By.xpath("//button[text()='Sign in']")).submit();
		
		String message = driver.findElement(By.xpath("//span[text()='Invalid credentials'][1]")).getText();
		
		System.out.println(message);
		
		String color = driver.findElement(By.xpath("//span[text()='Invalid credentials'][1]")).getCssValue("color");
		
	    System.out.println(color);
		
		
		
		

	}

}
