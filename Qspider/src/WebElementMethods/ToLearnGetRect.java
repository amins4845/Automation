package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetRect {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Rectangle All = driver.findElement(By.xpath("//input[@value='Search store']")).getRect();
		
		System.out.println(All.getHeight());
		System.out.println(All.getWidth());
		System.out.println(All.getX());
		System.out.println(All.getY());

	}

}
