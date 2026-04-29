package basicscripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickAndHold {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
		Thread.sleep(2000);
		Actions a = new Actions(driver);
		WebElement element = driver.findElement(By.id("circle"));
		a.clickAndHold().perform();
		a.clickAndHold(element).pause(Duration.ofSeconds(5)).release().perform();
		

	}

}
