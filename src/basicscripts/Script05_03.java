package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script05_03 {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.navigate().to("file:///C:/Users/sanna/OneDrive/Desktop/BasicPage.html");
	Thread.sleep(2000);
	WebElement link = driver.findElement(By.partialLinkText("Netflix "));
	link.click();

	}

}
