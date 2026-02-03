package ExecutionPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BlazeDemowbsite {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.get("https://blazedemo.com/");
		
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		driver.navigate().to("https://blazedemo.com/reserve.php");
		
		driver.findElement(By.xpath("//td[text()='Aer Lingus']//preceding-sibling::td/input")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("inputName")).sendKeys("Amin");
		driver.findElement(By.id("address")).sendKeys("Arekere Main Road");
		driver.findElement(By.id("city")).sendKeys("Benagluru");
		driver.findElement(By.id("state")).sendKeys("Karnataka");
		driver.findElement(By.id("zipCode")).sendKeys("560076");
		driver.findElement(By.id("creditCardNumber")).sendKeys("560076567897");
		driver.findElement(By.id("nameOnCard")).sendKeys("Amin Shaikh");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		driver.quit();

	}

}
