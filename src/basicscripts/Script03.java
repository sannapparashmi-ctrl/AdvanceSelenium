package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script03 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.fb.com");
		Thread.sleep(2000);
		WebElement emailTF = driver.findElement(By.name("email"));
		emailTF.sendKeys("sannappa.rashmi@gmail.com");
		
		

	}

}
