package basicscripts;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChangeBrowser {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	Thread.sleep(2000);
	Point p = new Point(700, -500);
	driver.manage().window().setPosition(p);

	}

}
