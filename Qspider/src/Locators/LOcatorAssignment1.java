package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LOcatorAssignment1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.redbus.in/");
		
		String Title = driver.getCurrentUrl();
		
		if (Title.equals("https://www.redbus.in/")) {
			
			System.out.println("Welcome page is displayed");
		}
		
		driver.findElement(By.xpath("//span[contains(text(),'Train tickets')]")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[contains(text(),'Live train')]")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//img[@alt='user profile']")).click();
		
    	driver.findElement(By.xpath("//button[text()='SignUp / Signin']")).click();
    	
    	Thread.sleep(5000);
		
		driver.findElement(By.xpath("//input[@placeholder='Enter your mobile number']")).sendKeys("9975603515");
		
		driver.quit();
		

	}

}
