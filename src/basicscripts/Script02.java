package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script02 {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demoapps.qspiders.com/ui?scenario=1");
	Thread.sleep(2000);
	WebElement nameTf = driver.findElement(By.id("name"));
	nameTf.sendKeys("Rashmi Sannappa");
	Thread.sleep(2000);
	WebElement emailTf = driver.findElement(By.id("email"));
	emailTf.sendKeys("sannappa.rashmi@gmail.com");
	Thread.sleep(2000);
	WebElement pswTf = driver.findElement(By.id("password"));
	pswTf.sendKeys("Thammi@123");
	Thread.sleep(2000);
	
	

	}

}
