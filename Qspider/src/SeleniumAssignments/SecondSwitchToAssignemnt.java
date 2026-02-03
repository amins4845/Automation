package SeleniumAssignments;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SecondSwitchToAssignemnt {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://shoppersstack.com/products_page/27");
		
		Thread.sleep(10000);
		
		driver.findElement(By.id("compare")).click();
		
		Set<String> allwindowids = driver.getWindowHandles();
		
		for (String id:allwindowids) {
			
			driver.switchTo().window(id);
			
			String url = driver.getCurrentUrl();
		
			if (url.equals("https://www.ebay.com/")) {
				
				 Point p = driver.manage().window().getPosition();
				 
				 System.out.println(p);
			}
			    
				else if (url.equals("https://www.flipkart.com/")) {
					
			      Dimension d = driver.manage().window().getSize();
			      
			      System.out.println(d);
			
				}
					else if (url.equals("https://www.amazon.in/")) {
						
						driver.close();
					}
				}
			}
	}

