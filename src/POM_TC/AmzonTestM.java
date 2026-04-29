package POM_TC;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.TestNGException;
import org.testng.annotations.Test;

public class AmzonTestM {
	@Test(priority=1,invocationCount=2)
	public void signup() {
		Reporter.log("I am a signup test method",true);
	}
	@Test(priority=2)
	public void login() {
		Assert.fail();
		Reporter.log("I am a login Test method",true);
	}
	@Test(priority=3)
	public void homepage() {
		Reporter.log("I ma a homepage etest method",true);
	}
    @Test(priority=4,dependsOnMethods = {"signup","login"},expectedExceptions = TestNGException.class)
    public void buynow() {
    	Reporter.log("I am a buynow test method",true);
    }
    @Test(priority=1)
    public void logout() {
    	Reporter.log("I am a logout test method",true);
    }
}
