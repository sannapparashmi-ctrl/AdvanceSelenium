package basicscripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase01 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com");
		String title = driver.getTitle();
		System.out.println("The Title of the page is"+ title);
		String currentUrl = driver.getCurrentUrl();
		System.out.println("The page URL id "+ currentUrl);
		Thread.sleep(2000);
		driver.quit();

	}

}
