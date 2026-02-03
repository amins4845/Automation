package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class ToFetchDataFromPropertyFile {

	public static void main(String[] args) throws FileNotFoundException {
		 
		//Create object of Fileinputstream to store Location of the testdatafile
		FileInputStream fis=new FileInputStream ("./TestData/CommonData.properties");
		
		//create file specific object
		Properties prob = new Properties();
		
		//Loading location into file type
		prob.load(fis);
		
		//Calling read methods
		
		String URL = prob.getPropertyValue("url");
		System.out.println(URL);
		
		String EMAIL = prob.getPropertyValue("email");
		System.out.println(EMAIL);
		
		String PASSWORD = prob.getPropertyValue("password");
		System.out.println(PASSWORD);
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get(URL);
		driver.findElement(By.xpath("//a[text()='Log in']"));
		
		
		
		

	}

}
