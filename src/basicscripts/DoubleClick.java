package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demo.guru99.com/test/simple_context_menu");
	Thread.sleep(2000);
	Actions a = new Actions(driver);
	a.doubleClick().perform();
	WebElement element = driver.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
	a.doubleClick(element).perform();
	
	}

}
