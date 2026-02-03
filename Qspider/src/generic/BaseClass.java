package generic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
	
	//made public static to access in different classes as well
	public static WebDriver driver; 
	
	@BeforeClass (groups={"SmokeTest","RegressionTest"})
	public void OpenBrowser() {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("-incognito");
		driver=new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		Reporter.log("OpenBrowser",true);
	}
	
	@BeforeMethod (groups={"SmokeTest","RegressionTest"})
	public void Login() {
		Reporter.log("Login",true);
	}
	
	@AfterMethod (groups={"SmokeTest","RegressionTest"})
	public void Logout() {
		Reporter.log("Logout",true);
	}
	
	@AfterClass (groups={"SmokeTest","RegressionTest"})
	public void CloseBrowser() {
		driver.quit();
		Reporter.log("CloseBrowser",true);
	}

}
