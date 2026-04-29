package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDisabledWithoutID {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/sanna/OneDrive/Desktop/BasicPage.html");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement element = driver.findElement(By.xpath("//input[@value='Admin@123']"));
		js.executeScript("arguments[0].value=''", element);
		js.executeScript("arguments[0].value='Entered new data'", element);
	
	}

}
