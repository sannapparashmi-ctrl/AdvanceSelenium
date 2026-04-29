package basicscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FirstSelectedOption {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("file:///C:/Users/sanna/OneDrive/Desktop/dropdown.html");
	WebElement dropdown = driver.findElement(By.id("country"));
	Select s = new Select(dropdown);
	s.selectByIndex(0);
	s.selectByIndex(3);
	WebElement firstSelectedOption = s.getFirstSelectedOption();
	System.out.println(firstSelectedOption.getText());
	driver.quit();
	
	}

}
