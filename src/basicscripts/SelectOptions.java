package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectOptions {

	public static void main(String[] args) throws InterruptedException {
       WebDriver driver = new ChromeDriver();
       driver.navigate().to("file:///C:/Users/sanna/OneDrive/Desktop/dropdown.html");
       WebElement dropdown = driver.findElement(By.id("country"));
       Select s = new Select(dropdown);
       if(s.isMultiple()) {
    	   s.selectByIndex(0);
    	   s.selectByValue("i");
    	   s.selectByVisibleText("US");
    	   s.selectByContainsVisibleText("H");
    	   Thread.sleep(2000);
    	   s.deselectByIndex(0);
    	   s.deselectByValue("i");
    	   s.deselectByVisibleText("US");
    	   s.deSelectByContainsVisibleText("H");
    	   //s.deselectAll();
       }else {
    	   System.out.println("The dropdown is single select");
    	   
       }
       driver.quit();
	}

}
