package basicscripts;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class CaptureScreenshotElement {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://orangehrm.com/en/contact-sales");
		WebElement element = driver.findElement(By.xpath("//button[.='Contact Sales']"));
		File temp = element.getScreenshotAs(OutputType.FILE);
		File perm = new File("./Screenshots/element.png");
		FileHandler.copy(temp, perm);
		driver.quit();
		
				

	}

}
