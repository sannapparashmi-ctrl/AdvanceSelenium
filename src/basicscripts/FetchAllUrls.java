package basicscripts;

import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchAllUrls {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/browser/multipleTabs?sublist=3");
		Thread.sleep(2000);
		WebElement element = driver.findElement(By.xpath("//button[.='Shop Now']"));
		element.click();
		String parentTab = driver.getWindowHandle();
		System.out.println(parentTab);
		Set<String> tabs = driver.getWindowHandles();
		for(String tab :tabs) {
			WebDriver chTab = driver.switchTo().window(tab);
			String currentUrl = chTab.getCurrentUrl();
			System.out.println(currentUrl);
			if(!(tab.equals(parentTab))){
				chTab.close();
			}
		}
	}

}
