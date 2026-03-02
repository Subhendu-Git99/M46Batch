package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {
	
	@Test(priority = 0)
	public void createAccount() {
		Reporter.log("account created",true);	
	}
	
	@Test(priority = -1)
public void updateAccount() {
	Reporter.log("account updated",true);
	}
	
	@Test(priority = 2)
public void deleteAccount() {
	Reporter.log("account deleted",true);
}

}
