package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragBy {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver = new ChromeDriver();
driver.get("https://demoapps.qspiders.com/ui/dragdrop/?sublist=0");
Thread.sleep(2000);
Actions a = new Actions(driver);
WebElement element = driver.findElement(By.xpath("(//div[.='Drag Me'])[5]"));
a.dragAndDropBy(element, 50, 20).perform();
	}

}
