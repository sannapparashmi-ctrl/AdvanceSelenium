package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script04 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		WebElement nameTF = driver.findElement(By.name("name"));
		nameTF.sendKeys("Rashmi Sannappa");
		WebElement emailTF = driver.findElement(By.name("email"));
		emailTF.sendKeys("sannappa.rashmi@gmail.com");
		WebElement pswTf = driver.findElement(By.name("password"));
		pswTf.sendKeys("Thammi@123");
		nameTF.clear();
		emailTF.clear();
		pswTf.clear();
		
		

	}

}
