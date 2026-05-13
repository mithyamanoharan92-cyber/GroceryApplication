package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {
	WebDriver driver;
	public ManageNewsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//a[@onclick='click_button(1)']")WebElement clickManageNews;
	@FindBy(xpath="//textarea[@id='news']")WebElement news;
	@FindBy(xpath="//button[@type='submit']")WebElement clickSave;
	@FindBy(xpath="//h3[@class='card-title']")WebElement getTextNews;
	public ManageNewsPage clickNewManageNews() {
		clickManageNews.click();
		return this;
	}
	public ManageNewsPage enterNews(String newsValue) {
		news.sendKeys(newsValue);
		return this;
	}
	public ManageNewsPage clickSave() {
		clickSave.click();
		return this;
	}
	public String getTextNews() {
		return getTextNews.getText();
	}

}
