package TestScript;
import org.testng.*;

import org.testng.annotations.*;

import generic.BaseClass;
@Listeners(generic.ListnerImplementationClass.class)
public class ComputerModule extends BaseClass {
    @Test (groups="SmokeTest")
	public void desktop() {
    	//Assert.fail();
		Reporter.log("desktop",true);
	}
    @Test (groups="RegressionTest",priority=2)
	public void noteBook() {
    	Reporter.log("notebook",true);
	}
//    @Test (groups="RegressionTest",priority=1)
//	public void accessories() {
//    	Reporter.log("accessories",true);
//	}
}
