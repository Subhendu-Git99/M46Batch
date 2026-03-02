package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOnMethod {

	@Test()
	public void createAccount() {
		Reporter.log("account created",true);	
	}
	
	@Test(dependsOnMethods = "createAccount")
public void updateAccount() {
	Reporter.log("account updated",true);
	}
	
	@Test(dependsOnMethods = "updateAccount")
public void deleteAccount() {
	Reporter.log("account deleted",true);
}


}
