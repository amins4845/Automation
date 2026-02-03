package ExecutionPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoaapsPracatice {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://demoapps.qspiders.com/");
		
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Javascript']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//td[text()='Levis Shirt']//preceding-sibling::td")).click();
		driver.findElement(By.xpath("//td[text()='SAMSUNG Galaxy']//preceding-sibling::td")).click();
		driver.findElement(By.xpath("//td[text()='APPLEIPhone']//preceding-sibling::td")).click();
		driver.findElement(By.xpath("//button[text()='Delete']")).click();
		
        Thread.sleep(2000);
		
		driver.switchTo().alert().dismiss(); //Alert popup
		
		driver.findElement(By.xpath("//a[text()='Prompt']")).click();
		//*Stalelement exception handling-becuase here after clicked on prompt url got changed
		driver.navigate().to("https://demoapps.qspiders.com/ui/alert/prompt?sublist=1");
		List<WebElement> checkboxes = driver.findElements(By.xpath("//input [@type='checkbox']"));
		
		for(WebElement ele:checkboxes) {
			
			ele.click();
			
			driver.findElement(By.xpath("//button[text()='Delete']")).click();
			
	        Thread.sleep(2000);
			
	        driver.switchTo().alert().sendKeys("Amin"); //prompt alert popup
	        
	        driver.switchTo().alert().dismiss();
	        
	        driver.quit();
		}

	}

}
