package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;

public class ManageContactPage {
	WebDriver driver;
	public ManageContactPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	PageUtility manage =new PageUtility();
	@FindBy(xpath="//a[@class='btn btn-sm btn btn-primary btncss']")WebElement clickAction;
	@FindBy(xpath="//input[@id='phone']")WebElement phonenumber;
	@FindBy(xpath="//textarea[@name='address']")WebElement address;
	@FindBy(xpath="//button[@type='submit']")WebElement updateButton;
	@FindBy(xpath="//h1[text()='Contact Us']")WebElement headTextContactInformation;
	public ManageContactPage clickAction() {
		clickAction.click();
		return this;
		
	}
	public ManageContactPage enterPhoneNumber(String phonenumberValue) {
		phonenumber.clear();
		phonenumber.sendKeys(phonenumberValue);
		return this;
	}
	public ManageContactPage enterAddress(String addressValue) {
		address.clear();
		address.sendKeys(addressValue);
		return this;
	}
	public ManageContactPage clickUpdateButton() {
		manage.selectjavaScriptExecuter(driver,updateButton );
		//JavascriptExecutor js = (JavascriptExecutor)driver;
		//js.executeScript("arguments[0].click();", updateButton);
		return this;
	}
	public boolean isheadTextContactInformation() {
		return headTextContactInformation.isDisplayed();
	}

}
