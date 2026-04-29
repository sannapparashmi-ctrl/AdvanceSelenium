package basicscripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderHandler {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demo.automationtesting.in/Slider.html");
	Thread.sleep(2000);
	Actions a = new Actions(driver);
	WebElement element = driver.findElement(By.xpath("//div[@id='slider']"));
	a.clickAndHold(element).pause(Duration.ofSeconds(2)).moveByOffset(70, 0).perform();
	Thread.sleep(2000);
	a.clickAndHold(element).pause(Duration.ofSeconds(2)).moveByOffset(-70,0).perform();
	
	
	}

}
