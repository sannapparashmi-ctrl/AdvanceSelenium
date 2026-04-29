package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {

	public static void main(String[] args) throws InterruptedException {
      WebDriver driver = new ChromeDriver();
      driver.get("http://flipkart.com/");
      Thread.sleep(2000);
      WebElement closetab = driver.findElement(By.xpath("//span[@role='button']"));
      closetab.click();
      WebElement search = driver.findElement(By.xpath("//input[@name='q']"));
      Thread.sleep(2000);
      search.sendKeys("mobiles");
      WebElement mobclick = driver.findElement(By.xpath("//button[@type='submit']"));
      mobclick.click();
      Thread.sleep(2000);
      WebElement search2 = driver.findElement(By.xpath("//div[.='Samsung Galaxy F06 5G (Bahama Blue, 64 GB)']"));
      Thread.sleep(2000);
      search2.click();
      Thread.sleep(2000);
      WebElement mobile =  driver.findElement(By.xpath("//div[@style=\'align-items:center;justify-content:center\']"));
      mobile.click();
	}

}
