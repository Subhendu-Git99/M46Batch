package testng;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Config {
	@Test
	public void testcase1() {
		Reporter.log("hello everyone",true);
	}
	
	@Test
	public void testcase2() {
		Reporter.log("hello to me",true);
	}
	
	@BeforeSuite
	public void beforesuite() {
		Reporter.log("estabalish db connection---beforesuite",true);
	}
	
	@AfterSuite	
	public void afteresuite() {
		Reporter.log("closing db connection---beforesuite",true);
	}
	
	@BeforeTest
	public void beforetest() {
		Reporter.log("used for parallel testing---beforetest",true);
	}
	
	@AfterTest
	public void aftertest() {
		Reporter.log("used for parallel testing---aftertest",true);
	}
	
	@BeforeClass
	public void beforeclass() {
		Reporter.log("launching the browser---beforeclass",true);
	}
	
	@AfterClass
	public void afterclass() {
		Reporter.log("closing the browser---afterclass",true);
	}
	
	@BeforeMethod
	public void beforemethod() {
		Reporter.log("login to an application---beforemethod",true);
	}
	
	@AfterMethod
	public void aftermethod() {
		Reporter.log("logout from an application---aftermethod",true);
	}


}
