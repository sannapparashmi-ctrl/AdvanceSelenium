package basicscripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollActions {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demoapps.qspiders.com/ui/scroll/newTabVertical");
	Thread.sleep(2000);
	Actions a = new Actions(driver);
	a.scrollByAmount(0,800).perform();
	a.scrollByAmount(0,-500).perform();
	

	}

}
