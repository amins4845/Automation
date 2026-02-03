package Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToLearnHoldAndClick {

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://yonobusiness.sbi.bank.in/yonobusinesslogin");
		
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("amin@123");
		
		Actions act=new Actions(driver);
		
		WebElement clhold = driver.findElement(By.xpath("//img[@src='assets/img/Revamp/icon_eye_close.svg']"));

		act.clickAndHold(clhold).perform();

	}

}
