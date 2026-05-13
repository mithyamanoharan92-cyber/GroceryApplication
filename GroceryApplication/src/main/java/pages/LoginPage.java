package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtility;

public class LoginPage {
	public WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
		
	}
	WaitUtility wait=new WaitUtility();
	@FindBy(xpath="//input[@name='username']")WebElement username;
	@FindBy(xpath="//input[@name='password']")	WebElement password;
	@FindBy(xpath="//button[text()='Sign In']")WebElement loginbutton;
	@FindBy(xpath="//p[text()='Dashboard']")WebElement dashboard;
	@FindBy(xpath="//b[text()='7rmart supermarket']")WebElement getHeadingText;
	public LoginPage enterUsername(String usernamevalue) {
		username.sendKeys(usernamevalue);
		return this;
	}
	public LoginPage enterPassword(String passwordvalue) {
		password.sendKeys(passwordvalue);
		return this;
	}
	public HomePage clickLogin() {
		wait.waitUntilElementToBeClickable(driver, loginbutton);
		loginbutton.click();
		return new HomePage(driver);
		
	}

	public boolean isdashboardDisplayed() {
		return dashboard.isDisplayed();
	}


public String getHeadingText() {
	return getHeadingText.getText();
}
}
