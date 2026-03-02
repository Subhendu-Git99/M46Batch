package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Sample1 {
	@Test
	public void A1() {
		Reporter.log("Execute A1",true);	
	}
	@Test
	public void a1() {
		Reporter.log("Execute a1",true);	
	}
	@Test
	public void AA() {
		Reporter.log("Execute AA",true);	
	}
	@Test
	public void aa() {
		Reporter.log("Execute aa",true);	
	}
	@Test
	public void bb() {
		Reporter.log("Execute bb",true);	
	}
	@Test
	public void BB() {
		Reporter.log("Execute BB",true);	
	}

}
