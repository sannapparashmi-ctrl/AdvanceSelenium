package POM_TC;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardAssertion {
@Test
public void hardAssertTest() {
	WebDriver driver = new ChromeDriver();
	driver.get("https://automationexercise.com/");
	SoftAssert sa = new SoftAssert();
	WebElement homePageHeading = driver.findElement(By.xpath("//span[.='Automation']"));
	String expectedText = "Automation";
	String actualText = homePageHeading.getText();
	sa.assertEquals(actualText, expectedText);
	//Assert.assertEquals(actualText, expectedText);
	System.out.println("Validation process finished");
	driver.quit();
	sa.assertAll();
}
}
