package basicscripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestngTest1 {

	@Test
	public void test1() {
		WebDriver driver = new ChromeDriver();
		Reporter.log("New Project", true);
		driver.quit();
	}
}
