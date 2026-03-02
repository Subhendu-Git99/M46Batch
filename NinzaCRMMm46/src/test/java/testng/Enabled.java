package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {
	@Test(enabled = false)
	public void Tiger() {
		Reporter.log("Execute Tiger",true);	
	}
	@Test(enabled = true)
	public void Lion() {
		Reporter.log("Execute Lion",true);	
	}
	@Test(enabled = false)
	public void bear() {
		Reporter.log("Execute bear",true);	
	}
	@Test(enabled = true)
	public void snake() {
		Reporter.log("Execute snake",true);	
	}

}
