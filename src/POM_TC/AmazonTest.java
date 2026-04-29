package POM_TC;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class AmazonTest extends BaseAnnotation{
@Test
public void testCase1() {
	Reporter.log("This is my test method - 1",true);
}
@Test
public void testCase2() {
	Reporter.log("This is my test method - 2",true);
}
	
}
	