package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.PageUtility;

public class AdminUsersPage {
	WebDriver driver;
	public AdminUsersPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);

	}
	PageUtility page=new PageUtility();

    @FindBy(xpath="//input[@id='username']")WebElement username;
    @FindBy(xpath="//input[@id='password']")WebElement password;
	@FindBy(xpath="//a[contains(@class,'btn btn-rounded btn-danger')]")WebElement addNew;
	@FindBy(id="user_type")WebElement dropdown;
	@FindBy(xpath="//button[@type='submit' and @name='Create']")WebElement buttonsave;
	@FindBy(xpath="//h4[text()='Admin Users']")WebElement headingText;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-primary']") WebElement buttonsearch;
	@FindBy(xpath="//input[@id='un']")WebElement searchUsername;
	@FindBy(xpath="//select[@id='ut']")WebElement searchUsertype;
	@FindBy(xpath="//button[@type='submit' and @name='Search']")WebElement submitSerach;
	@FindBy(xpath="//h4[text()='Search Admin Users']")WebElement headingTextSerach;
	
	public  AdminUsersPage addNewAdminUsers() {
		addNew.click();
		return this;
	}
	public AdminUsersPage enterUsername(String usernameval) {
		username.sendKeys(usernameval);
		return this;
		
	}
	public AdminUsersPage enterPassword(String passwordval) {
		password.sendKeys(passwordval);
		return this;
	}
	
	public AdminUsersPage Enterdropdownvalue() {
		page.selectDragandDropWithText(dropdown,"Admin");
		//Select select=new Select(dropdown);
		//select.selectByVisibleText("Admin");
		return this;
	}
	public AdminUsersPage clickSave() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(buttonsave));
		buttonsave.click();
		return this;
	}
	public String getHeadingText() {
		return headingText.getText();
	}
	//SEARCH PAGE
	public AdminUsersPage buttonsearch() {
		buttonsearch.click();
		return this;
		
	}
	public  AdminUsersPage searchUsername(String usernameval) {
		searchUsername.sendKeys(usernameval);
		return this;
		
	}
	public AdminUsersPage searchUsertype() {
		page.selectDragandDropWithText(searchUsertype, "Admin");
		//Select select=new Select(searchUsertype);
		//select.selectByVisibleText("Admin");
		return this;
	}
	public AdminUsersPage submitSearch() {
		submitSerach.click();
		return this;
		
	}
	public String getHeadingTextSearch() {
		return headingTextSerach.getText();
	}
	
	

}
