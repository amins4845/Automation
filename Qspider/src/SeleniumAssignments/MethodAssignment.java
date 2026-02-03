package SeleniumAssignments;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MethodAssignment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
	   WebDriver driver=new ChromeDriver();
	   
	   driver.get("https://www.redbus.in/"); 
	   driver.manage().window().maximize(); // Opening redbus application in maximize mode
	   
	   String expectedurl = "https://www.redbus.in/" ;
	   
	   String currenturl = driver.getCurrentUrl();
	   
	   if (currenturl.equals(expectedurl)) {    // Verifying webpage is loaded or not
		   
		   System.out.println("Homepage is Displayed");
	   }
	   else 
	   {
		   System.out.println("Webpage is not loaded");  
	   }
	   
        Dimension size = driver.manage().window().getSize(); //Getting the height and width ad printing it
        
        System.out.println(size.getHeight());
        System.out.println(size.getWidth());
        
        driver.manage().window().setPosition(new Point(350,450)); //Setting the new position
        
        Thread.sleep(5000);
        
        driver.manage().window().setSize(new Dimension(650, 350)); //Resizing the Width and height
        
        driver.navigate().back(); //Navigating to back
        
        Thread.sleep(2000);
        
        driver.navigate().forward(); //Navigating to forward
        
        Thread.sleep(2000);
        
        driver.navigate().refresh(); ///Refreshing the URL
        
        System.out.println(currenturl);
        
        driver.quit(); //Quiting the Window
        
	}
	

}
