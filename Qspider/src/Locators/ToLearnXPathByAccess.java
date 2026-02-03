package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnXPathByAccess {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/Amin.shaikh/Desktop/table.html");
		
//		String Srno = driver.findElement(By.xpath("//td[text()='708']/preceding-sibling::td")).getText();
//		
//		Static Xpath-//td[text()='708']
//		
//		System.out.println(Srno);
		
		String Empsalary = driver.findElement(By.xpath("//td[text()='708']/following-sibling::td[2]")).getText();
		System.out.println(Empsalary);
		
		
		
		
		
	}

}
