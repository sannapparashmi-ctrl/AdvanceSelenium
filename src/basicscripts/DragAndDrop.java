package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demoapps.qspiders.com/ui/dragdrop/dragtocorrect?sublist=0");
	Thread.sleep(2000);
	Actions a = new Actions(driver);
	WebElement mobileCharger = driver.findElement(By.xpath("//div[.='Mobile Charger']"));
	WebElement mobileCover = driver.findElement(By.xpath("//div[.='Mobile Cover']"));
	WebElement mobileAccessories = driver.findElement(By.xpath("//div[.='Mobile Accessories']"));
	a.dragAndDrop(mobileCharger,mobileAccessories ).perform();
	a.dragAndDrop(mobileCover, mobileAccessories).perform();
	}

}
