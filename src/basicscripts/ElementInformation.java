package basicscripts;



import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementInformation {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demoapps.qspiders.com/ui/link?sublist=0");
	Thread.sleep(2000);
	WebElement kidsLink = driver.findElement(By.id("kids"));
	
	String tagName = kidsLink.getTagName();
	System.out.println("The element tag name is :\n"+tagName);
	
	String text = kidsLink.getText();
	System.out.println("The element text value is :\n"+text);
	
	String attributeValue = kidsLink.getAttribute("href");
	System.out.println("The element attribute value is :\n"+attributeValue);
	
	String cssValue = kidsLink.getCssValue("box-sizing");
	System.out.println("The element cssValue is :\n"+cssValue);
	
	Dimension size = kidsLink.getSize();
	System.out.println("The element size is :\n"+size);
	int height = size.getHeight();
	int width = size.getWidth();
	System.out.println("The element height is :\n"+height);
	System.out.println("The elemnet width is :\n"+width);
	
	Point location = kidsLink.getLocation();
	System.out.println("The element location is :\n"+location);
	int x = location.getX();
	int y = location.getY();
	System.out.println("The element position X is :\n"+x);
	System.out.println("The element position Y is :\n"+y);
	
	Rectangle rect = kidsLink.getRect();
	System.out.println("The element rectangle is :\n"+rect);
	
	String areaRole = kidsLink.getAriaRole();
	System.out.println("The element area role is :\n"+areaRole);
	
	String accessibleName = kidsLink.getAccessibleName();
	System.out.println("The element accessible name is :\n"+accessibleName);
	driver.quit();
	
	
	}

}
