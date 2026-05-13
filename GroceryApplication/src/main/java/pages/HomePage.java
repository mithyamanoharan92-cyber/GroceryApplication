package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//a[@class='nav-link' and contains(., 'Admin')]")WebElement admin;
	@FindBy(xpath="//a[@class='dropdown-item' and contains(., 'Logout')]")WebElement logout;
	@FindBy(xpath="//a[contains(@href,'list-admin') and (@class='small-box-footer')]") WebElement adminusers;
	@FindBy(xpath="//h4[text()='Admin Users']")WebElement headingTextadminusers;

	@FindBy(xpath="//a[contains(@href,'list-contact') and (text()='More info ' )]")WebElement manageContactInfo;
	@FindBy(xpath="//h1[text()='Contact Us']")WebElement headtextContact;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news' and @class='small-box-footer']") WebElement manageNewsInfo;
	@FindBy(xpath="//h1[text()='Manage News']")WebElement getTextManageNews;
	

public HomePage clickAdmin() {
	admin.click();
	return this;
	
}
public LoginPage clickLogout() {
	logout.click();
	return new LoginPage(driver);
	
}
public AdminUsersPage clickAdminUsers() {
	adminusers.click();
	return new AdminUsersPage(driver);
}
public boolean isadminusersDisplayed() {
	return headingTextadminusers.isDisplayed();
}

public ManageContactPage manageContactInfo() {
	manageContactInfo.click();
	return new ManageContactPage(driver);
	
}
public String getHeadingText() {
	return headtextContact.getText();
}
public ManageNewsPage clickMnanageNewsInfo() {
	manageNewsInfo.click();
	return new ManageNewsPage(driver);
}
public String getTextofManageNews() {
	return getTextManageNews.getText();
	
	
}
}
