package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElementRefException {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.facebook.com/");
	WebElement usnTf = driver.findElement(By.name("email"));
	usnTf.sendKeys("sannappa.rashmi@gmail.com");
	driver.navigate().refresh();
	usnTf.sendKeys("sannappa.rashmi@gmail.com");
	
	}

}
