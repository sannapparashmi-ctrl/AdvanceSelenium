package basicscripts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPopup {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demoapps.qspiders.com/ui/alert");
	Thread.sleep(2000);
	WebElement element = driver.findElement(By.xpath("//input[@type='checkbox']"));
	WebElement deleteButton = driver.findElement(By.id("deleteButton"));
	element.click();
	Thread.sleep(2000);
	deleteButton.click();
	Thread.sleep(2000);
	Alert popup = driver.switchTo().alert();
	String text = popup.getText();
	System.out.println(text);
	//popup.sendKeys("I am deleting the product");
	popup.accept();
	
	//popup.dismiss();

	}

}
