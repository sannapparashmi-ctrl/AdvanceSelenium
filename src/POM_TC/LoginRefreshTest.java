package POM_TC;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginRefreshTest {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui/login?scenario=1");
		LoginPage lp = new LoginPage(driver);
		lp.enterUsn("UserName1");
		driver.navigate().refresh();
		lp.enterUsn("UserName2");
		

	}

}
