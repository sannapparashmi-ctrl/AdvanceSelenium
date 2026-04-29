package basicscripts;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RobotClass {

	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		Actions a = new Actions(driver);
		WebElement element = driver.findElement(By.xpath("(//span[.='Forgotten password?'])[1]"));
	    a.contextClick(element).perform();
	    Thread.sleep(2000);
	    Robot r = new Robot();
	    for (int i=0; i<4; i++) {
	    	r.keyPress(KeyEvent.VK_DOWN);
	    	r.keyRelease(KeyEvent.VK_DOWN);
	    	}
           r.keyPress(KeyEvent.VK_ENTER);
           r.keyRelease(KeyEvent.VK_ENTER);
	}

}
