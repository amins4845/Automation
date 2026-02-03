package javaScriptExecutor;

import java.time.LocalDateTime;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollToBottomofPage {

	public static void main(String[] args) throws InterruptedException {
	 
		WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		//LocalDateTime.now().toString().replace(":", "-");
		
		driver.get("https://www.cricbuzz.com/");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0,document.body.scrollHeight");
		
		Thread.sleep(2000);
		
		js.executeScript("window.scrollTo(0,-document.body.scrollHeight");
		
		
		

	}

}
