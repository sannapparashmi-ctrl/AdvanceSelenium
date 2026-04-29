package basicscripts;

import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ReverseUsingCollection {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.navigate().to("https://orangehrm.com/en/contact-sales");
	WebElement dropdown = driver.findElement(By.xpath("//select[@name='Country']"));
	Select s = new Select(dropdown);
	List<WebElement> allOptions = s.getOptions();
	Collections.reverse(allOptions);
	for(WebElement option : allOptions) {
		System.out.println(option.getText());
	
	}
driver.quit();
	}

}
