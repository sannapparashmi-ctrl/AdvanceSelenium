package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webelement2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/checkbox?sublist=0");
		Thread.sleep(2000);
		WebElement emailCB = driver.findElement(By.id("domain_a"));
		if(emailCB.isDisplayed()) {
			System.out.println("The checkbox is visible");
			if(emailCB.isEnabled()) {
				System.out.println("The checkbox is  enabled");
				if(emailCB.isSelected()) {
					System.out.println("The checkbox is selected");
				}else {
					System.out.println("The checkbox is not selected");
				}
			}else {
				System.out.println("The checkbox is not enabled");
			}
			
		}else {
			System.out.println("The checkbox is not visible");
		}
		
	}

}
