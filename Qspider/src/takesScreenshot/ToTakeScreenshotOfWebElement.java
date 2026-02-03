package takesScreenshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ToTakeScreenshotOfWebElement {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/");
		
		Thread.sleep(2000);
		
		WebElement ss = driver.findElement(By.xpath("//img[@referrerpolicy='origin-when-cross-origin']"));
		
		File temp = ss.getScreenshotAs(OutputType.FILE);
		File dest =new File("./screenshots/ele.png");
		FileHandler.copy(temp, dest);

	}

}
