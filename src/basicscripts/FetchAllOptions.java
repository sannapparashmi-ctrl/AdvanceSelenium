package basicscripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FetchAllOptions {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("file:///C:/Users/sanna/OneDrive/Desktop/dropdown.html");
	WebElement dropdown = driver.findElement(By.id("country"));
	Select s = new Select(dropdown);
	List <WebElement> options = s.getOptions();
	for(WebElement option : options) {
		String text = option.getText();
		System.out.println(text);
	}
	driver.quit();
	}

}
