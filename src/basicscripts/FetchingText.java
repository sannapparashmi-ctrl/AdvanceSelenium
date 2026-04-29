package basicscripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingText {

	public static void main(String[] args) throws InterruptedException {
		
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.flipkart.com/");
	 Thread.sleep(2000);
	 WebElement closeIt = driver.findElement(By.xpath("//span[@role='button']"));
	    closeIt.click();
	    List<WebElement> links = driver.findElements(By.xpath("//a"));
	    int noOfLinks = links.size();
	    System.out.println("The number of links in the web page is :\n"+noOfLinks);
	    for (WebElement link : links) {
	    
	    	System.out.println("Text value of the links\n"+link.getText());
	    }
	    
	}

}
