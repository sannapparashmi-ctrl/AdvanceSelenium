package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrpt05 {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.google.com/maps");
	Thread.sleep(2000);
	WebElement direct = driver.findElement(By.cssSelector("button[aria-label='Directions']"));
	direct.click();
	Thread.sleep(2000);
	WebElement startPoint = driver.findElement(By.cssSelector("input[aria-label='Choose starting point, or click on the map...']"));
	startPoint.sendKeys("Mejastic");
	Thread.sleep(2000);
	WebElement endingPoint = driver.findElement(By.cssSelector("input[aria-label='Choose destination, or click on the map...']"));
	endingPoint.sendKeys("Vijaynagar");
	Thread.sleep(2000);
	WebElement search = driver.findElement(By.cssSelector("[class='j9zajd'][vet='17307']"));
	search.click();
	}
	

}
