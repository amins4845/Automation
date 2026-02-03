package TestScript;
import org.testng.*;
import org.testng.annotations.*;

import generic.BaseClass;
public class ElectronicsModule extends BaseClass{

	    @Test (groups="SmokeTest")
		public void camera() {
			Reporter.log("camera",true);
		}
	    @Test (groups="RegressionTest")
		public void Mobile() {
	    	Reporter.log("Mobile",true);
		}
	    @Test (groups="RegressionTest")
		public void photo() {
	    	Reporter.log("photo",true);
		}
}
