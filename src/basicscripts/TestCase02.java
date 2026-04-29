package basicscripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase02 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
	    driver.get("https://www.amazon.com");
	    System.out.println("Title "+ driver.getTitle());
	    System.out.println("Current URL " +driver.getCurrentUrl());
	    System.out.println("Source Page " +driver.getPageSource());
	    Thread.sleep(2000);
	    driver.quit();
	    
	    
	    
		
	}

}
