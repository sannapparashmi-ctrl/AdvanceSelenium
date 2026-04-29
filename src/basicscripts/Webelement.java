package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webelement {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demoapps.qspiders.com/ui/login");
	Thread.sleep(2000);
	WebElement emailTf = driver.findElement(By.id("email"));
	emailTf.sendKeys("sannappa.rashmi@gmail.com");
	WebElement passTf = driver.findElement(By.id("password"));
	passTf.sendKeys("sannappa.rashmi@123");
	WebElement eyeIcon = driver.findElement(By.xpath("//section/span/span"));
	eyeIcon.click();
	emailTf.clear();
	WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
	loginBtn.submit();
	Thread.sleep(2000);
	driver.quit();

	
	}

}
