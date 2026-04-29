package basicscripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MutipleElements_Reverse {

	public static void main(String[] args) {
   WebDriver driver = new ChromeDriver();
   driver.get("file:///C:/Users/sanna/OneDrive/Desktop/checkbox.html");
   List<WebElement> boxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
   int noOfEles = boxes.size();
   System.out.println("The no of elements in the collection is : "+ noOfEles);
   for(WebElement checkbox : boxes) {
	   checkbox.click();
   }
	   
  }

}
