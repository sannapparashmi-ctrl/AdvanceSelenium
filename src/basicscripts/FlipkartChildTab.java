package basicscripts;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartChildTab {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		WebElement closeIt = driver.findElement(By.xpath("//span[@role='button']"));
		closeIt.click();
		Thread.sleep(2000);
		WebElement search = driver.findElement(By.xpath("//form//div//button[@type='submit']"));
		search.click();
		WebElement text = driver.findElement(By.xpath("//form//div//input[@type='text']"));
		text.sendKeys("Samsung");
		search.click();
        Thread.sleep(2000);
        WebElement mobile = driver.findElement(By.xpath("//div//img[@alt='Samsung MUF-128DA/APC 128 GB Pen Drive Compatible with Laptop, Tablet USB 3.1 Metal Case']"));
        mobile.click();
        Set<String> tabs = driver.getWindowHandles();
        Iterator<String> it = tabs.iterator();
        String parent = it.next();
        System.out.println(parent);
        String child = it.next();
        Thread.sleep(2000);
        driver.switchTo().window(child);
        Thread.sleep(2000);
        WebElement product = driver.findElement(By.xpath("//div[@style='flex-direction: row; align-items: center; height: 44px;']"));
        product.click();
        Thread.sleep(2000);
        driver.quit();
		
		
		
	}

}
