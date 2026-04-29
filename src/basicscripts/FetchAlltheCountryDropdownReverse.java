package basicscripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FetchAlltheCountryDropdownReverse {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://orangehrm.com/en/contact-sales");
		WebElement dropdown = driver.findElement(By.xpath("//select[@name='Country']"));
		Select s = new Select(dropdown);
		List<WebElement> allOptions = s.getOptions();
		int noOfOptions = allOptions.size();
		System.out.println("The no of countries in the dropdown are "+ noOfOptions);
		for (int i = noOfOptions-1; i>=0;i--){
		
			System.out.println(allOptions.get(i).getText());
		}
     driver.quit();
     
	}

}
