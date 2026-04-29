package POM_TC;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver;
	//locators
	final private By emailTf = By.id("email");
	final private By pswTf = By.id("password");
	final private By loginBtn = By.xpath("//button[@type='submit']");
	//constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	//action methods
	public void enterUsn(String usn) {
		driver.findElement(emailTf).sendKeys(usn);	
	}
	public void enterPsw(String psw) {
		driver.findElement(pswTf).sendKeys(psw);
	}
	public void doLogin() {
		driver.findElement(loginBtn).click();
	}
	
}
