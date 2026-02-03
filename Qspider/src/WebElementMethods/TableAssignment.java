package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableAssignment {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("file:///D:/Craft%20Silicon%20Training/Selenium%20practice/movie%20ratings.html");
		
		String Collection = driver.findElement(By.xpath("(//td[text()='KGF']/following-sibling::td)[1]")).getText();
		System.out.println("The collection of KGF is "+Collection);
		
		String Position = driver.findElement(By.xpath("(//td[text()='Kantara']/preceding-sibling::td)")).getText();
		System.out.println("The Position Of Kantara is "+Position);
		
		String Rating = driver.findElement(By.xpath("(//td[text()='Pushpa']/following-sibling::td)[2]")).getText();
		System.out.println("The IMDB rating of Pushpa is "+Rating);

	}

}
