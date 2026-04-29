package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script05 {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.navigate().to("file:///C:/Users/sanna/OneDrive/Desktop/BasicPage.html");
	WebElement cb = driver.findElement(By.className("box"));
	Thread.sleep(2000);
	cb.click();
	Thread.sleep(2000);
	cb.click();
	

	}

}
