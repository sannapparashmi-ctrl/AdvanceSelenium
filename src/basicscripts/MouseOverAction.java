package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOverAction {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver = new ChromeDriver();
driver.get("https://demoapps.qspiders.com/");
Thread.sleep(2000);
Actions a = new Actions(driver);
WebElement element = driver.findElement(By.xpath("//p[.='UI Testing Concepts']"));
a.moveToElement(element).perform();
a.moveToElement(element, 5, 5).perform();

	}

}
