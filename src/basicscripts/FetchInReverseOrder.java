package basicscripts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FetchInReverseOrder {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://orangehrm.com/en/contact-sales");
		WebElement dropdown = driver.findElement(By.id("Form_getForm_Country"));
		ArrayList<String> list = new ArrayList<String>();
		Select s = new Select(dropdown);
		List<WebElement> options = s.getOptions();
		for (WebElement option : options) {
			String text = option.getText();
			list.add(text);
		}
		Collections.sort(list, Collections.reverseOrder());
		for (String value: list) {
			System.out.println(value);
		}
		driver.quit();
		
	}

}
