package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FirefoxNotificationPopup {

	public static void main(String[] args) throws InterruptedException {
		FirefoxOptions fo = new FirefoxOptions();
		fo.addPreference("dom.webnotifications.enabled", false);
        WebDriver driver = new FirefoxDriver(fo);
        driver.get("https://demoapps.qspiders.com/ui/browserNot");
        Thread.sleep(2000);
        WebElement element = driver.findElement(By.id("browNotButton"));
        element.click();
	}

}
