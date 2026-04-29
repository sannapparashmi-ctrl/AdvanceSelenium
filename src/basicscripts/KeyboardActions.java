package basicscripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActions {

	public static void main(String[] args) throws InterruptedException {

    WebDriver driver = new ChromeDriver();
      driver.get("file:///C:/Users/sanna/OneDrive/Desktop/BasicPage.html");
      Thread.sleep(2000);
      Actions a = new Actions(driver);
      WebElement usnTf = driver.findElement(By.id("user name"));
      WebElement pswTf = driver.findElement(By.name("psw"));
      a.keyDown(usnTf, Keys.CONTROL).sendKeys("a").pause(Duration.ofSeconds(2)).sendKeys("x").keyUp(pswTf, Keys.CONTROL).perform();
      a.keyDown(pswTf, Keys.CONTROL).sendKeys("V").pause(Duration.ofSeconds(2)).perform();
      
      
      

	}

}
