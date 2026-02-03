package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartWebElementMethodAssignment {

	public static void main(String[] args) throws InterruptedException 
    {
	   WebDriver driver =new ChromeDriver();
	   driver.manage().window().maximize();
	   
	   driver.get("https://www.flipkart.com/");
	   
	   Thread.sleep(4000);
	   driver.findElement(By.xpath("//input[@title=\"Search for Products, Brands and More\"]")).sendKeys("Mobiles");
	   
	   driver.findElement(By.xpath("//button[@type='submit']")).click();
	   Thread.sleep(4000);
	   driver.findElement(By.xpath("//div[contains(text(),'POCO C71 (Cool Blue, 128 GB)')]")).click();
	   
	   String price=driver.findElement(By.xpath("(//div[text()='₹6,799'])[1]")).getText();
	   
	   System.out.println(price);
	   
	   driver.quit();
	   
    }
	}
