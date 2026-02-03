package TestScript;
import org.testng.*;
import org.testng.annotations.*;

import generic.BaseClass;
public class FashionModule extends BaseClass{

    @Test (groups="SmokeTest")
	public void shoes() {
		Reporter.log("shoes",true);
	}
    @Test (groups="RegressionTest")
	public void dress() {
    	Reporter.log("dress",true);
	}
    @Test (groups="RegressionTest")
	public void apparels() {
    	Reporter.log("apparels",true);
	}
}
