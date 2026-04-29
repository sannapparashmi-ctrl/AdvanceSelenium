package basicscripts;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleDisabledElement {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("file:///C:/Users/sanna/OneDrive/Desktop/BasicPage.html");
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("document.getElementById('user name').value=''");
	js.executeScript("document.getElementById('user name').value='Entered new data'");
	}

}
