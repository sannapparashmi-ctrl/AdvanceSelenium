package basicscripts;



import org.openqa.selenium.io.FileHandler;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenshot {

	public static void main(String[] args) throws Exception {
     WebDriver driver = new ChromeDriver();
     driver.get("https://amazon.com");
     Thread.sleep(2000);
     TakesScreenshot ts = (TakesScreenshot)driver;
     File temp = ts.getScreenshotAs(OutputType.FILE);
     File perm = new File("./Screenshots/amazon.png");
     FileHandler.copy(temp,perm);
     driver.quit();
    

	}

}
