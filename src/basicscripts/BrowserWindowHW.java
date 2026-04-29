package basicscripts;



import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserWindowHW {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		Dimension size = driver.manage().window().getSize();
		System.out.println("The browser size is : "+ size);
		int width = size.getWidth();
		int height = size.getHeight();
		System.out.println("The browser height is "+ width);
		System.out.println("The browser height is "+ height);
				driver.quit();
	}

}
