package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentToFetchData {

	public static void main(String[] args) throws IOException {
		
		FileInputStream fis= new FileInputStream("./TestData/CommonData.properties");
		
		Properties prop=new Properties();
		
		prop.load(fis);
		
		String URL = prop.getProperty("url");
		System.out.println(URL);
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get(URL);
		
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		
		FileInputStream fis1=new FileInputStream("./TestData/TestScriptData.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis1);
		
		String Firstname = wb.getSheet("TestScriptData").getRow(1).getCell(0).getStringCellValue();
		System.out.println(Firstname);
		
		String Lastname = wb.getSheet("TestScriptData").getRow(1).getCell(1).getStringCellValue();
		System.out.println(Lastname);
		
		String Email = wb.getSheet("TestScriptData").getRow(1).getCell(2).getStringCellValue();
		System.out.println(Email);
		
		String Password = wb.getSheet("TestScriptData").getRow(1).getCell(3).getStringCellValue();
		System.out.println(Password);
		
		String ConfirmPassword = wb.getSheet("TestScriptData").getRow(1).getCell(4).getStringCellValue();
		System.out.println(ConfirmPassword);
		
		driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys(Firstname);
		driver.findElement(By.xpath("//input[@id='LastName']")).sendKeys(Lastname);
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(Email);
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(Password);
		driver.findElement(By.xpath("//input[@id='ConfirmPassword']")).sendKeys(ConfirmPassword);
		
		
		
		

	}

}
