package POM_TC;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseAnnotation {
	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("This is my before suite execution",true);
	}
    @BeforeTest
    public void beforeTest() {
    	Reporter.log("This is my before Test execution",true);
    }
    @BeforeClass
    public void beforeClass() {
    	Reporter.log("This is my before Test class execution",true);
    }
    @BeforeMethod
    public void beforeMethos() {
    	Reporter.log("THis is my before Test method execution", true);
    }
    @AfterMethod
    public void afterMethod() {
    	Reporter.log("This is my after Test method execution", true);
    }
    @AfterClass
    public void afterClass() {
    	Reporter.log("This is my after Test Class execution", true);
    }
    @AfterTest
    public void afterTest() {
    	Reporter.log("This is my after Test execution",true);
    }
    @AfterSuite
    public void afterSuite() {
    	Reporter.log("This is my after suite execution",true);
    }
}

