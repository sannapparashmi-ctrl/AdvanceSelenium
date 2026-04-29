package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script01 {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.fb.com");
		WebElement usnTf = driver.findElement(By.id("_R_1h6kqsqppb6amH1_"));
		usnTf.sendKeys("sannappa.rashmi@gmail.com");
		
	}

}
