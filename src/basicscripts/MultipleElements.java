package basicscripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElements {

	public static void main(String[] args) throws InterruptedException {
   WebDriver driver = new ChromeDriver();
   driver.get("file:///C:/Users/sanna/OneDrive/Desktop/checkbox.html");
   List<WebElement> boxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
   int noOfEles= boxes.size();
   System.out.println("The total elements in the collection is :"+ noOfEles);
   for(int i=0; i<noOfEles; i++) {
	   WebElement checkbox = boxes.get(i);
	   checkbox.click();
   }
   Thread.sleep(2000);
    driver.quit();

	}

}
