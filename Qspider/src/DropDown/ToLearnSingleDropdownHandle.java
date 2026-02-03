package DropDown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToLearnSingleDropdownHandle {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Amin.shaikh/Desktop/Dropdown%20page.html");
		
		WebElement month = driver.findElement(By.xpath("//select[@id='Month']"));
		
		Select sel= new Select(month);
		sel.selectByIndex(0);
		//sel.selectByValue("5");
		//sel.selectByVisibleText("March");
		
		
		

	}

}
