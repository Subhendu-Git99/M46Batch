package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Sample {
	@Test
	public void zepto() {
		Reporter.log("Order from xepto",true);	
	}
	@Test
	public void flipkart() {
		Reporter.log("Order from flipkart",true);	
	}
	@Test
	public void blinkit() {
		Reporter.log("Order from blinkit ",true);	
	}
	@Test
	public void amazon() {
		Reporter.log("Order from amazon",true);	
	}
	@Test
	public void instamart() {
		Reporter.log("Order from instamart",true);	
	}


}
