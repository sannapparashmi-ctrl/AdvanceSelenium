package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class NotificationPopup {

	public static void main(String[] args) throws InterruptedException {
    ChromeOptions co = new ChromeOptions();
    co.addArguments("--disable-notifications");
    WebDriver driver = new ChromeDriver(co);
    driver.get("https://demoapps.qspiders.com/ui/browserNot");
    Thread.sleep(2000);
    WebElement element = driver.findElement(By.id("browNotButton"));
    element.click();

	}

}
