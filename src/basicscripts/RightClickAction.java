package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickAction {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demo.guru99.com/test/simple_context_menu");
	Actions a = new Actions(driver);
	WebElement element = driver.findElement(By.xpath("//span[.='right click me']"));
	//a.contextClick().perform();
	a.contextClick(element).perform();
	

	}

}
