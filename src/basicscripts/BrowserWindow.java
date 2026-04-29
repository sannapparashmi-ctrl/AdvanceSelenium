package basicscripts;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserWindow {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		Point position = driver.manage().window().getPosition();
		System.out.println("Thev browser position in X and Y : "+ position);
		int x = position.getX();
		int y = position.getY();
		System.out.println("The browser position in x : " + x);
		System.out.println("The browser position in x : " + y);
		driver.quit();
		
	}

}
