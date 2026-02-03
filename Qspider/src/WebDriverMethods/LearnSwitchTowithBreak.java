package WebDriverMethods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnSwitchTowithBreak {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://shoppersstack.com/products_page/27");
		
		Thread.sleep(10000);
		
		driver.findElement(By.id("compare")).click();
		
		Set<String> allwindowIds = driver.getWindowHandles();
		
		for (String id:allwindowIds) {
			
			driver.switchTo().window(id);
			
			String url=driver.getCurrentUrl();
			
			if (url.equals("https://www.amazon.in/"))
				
				break;
		}
		
		driver.manage().window().maximize();		
	}
}
