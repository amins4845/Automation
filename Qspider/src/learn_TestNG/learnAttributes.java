package learn_TestNG;
import org.testng.*;
import org.testng.annotations.*;

public class learnAttributes {
	 
	@Test(priority=1,invocationCount=2)
	public void register() {
		//Assert.fail();
		Reporter.log("Register",true);
	}
	
	@Test(priority=0,dependsOnMethods="register")
	public void login() {
		Reporter.log("Login",true);
	}
	
	@Test(priority=2,enabled=true)
	public void search() {
		Reporter.log("Search",true);
	}

}
