package learn_TestNG;

import org.testng.*;
import org.testng.annotations.*;
public class Demo {
	@Test
public void demo1() {
	System.out.println("Hello World");// It will only print in console
}
	@Test
public void demo2() {
	Reporter.log("Hi World");//It will only print in report
}
	@Test
public void demo3() {
	Reporter.log("World",true);//It will print in report and console
}
}
