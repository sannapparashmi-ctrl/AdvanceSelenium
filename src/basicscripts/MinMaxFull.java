package basicscripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MinMaxFull {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		//driver.get("https://www.netflix.com");
		driver.manage().window().minimize();
		driver.manage().window().maximize();
		driver.quit();
		

	}

}
