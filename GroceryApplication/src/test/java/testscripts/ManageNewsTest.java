package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import mainproject.BaseClass;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;

public class ManageNewsTest extends BaseClass{
	HomePage home;
	ManageNewsPage news;

	@Test(description="verify Whether User is Able to Add News")
	public void verifyWhetherUserIsAbleToAddNews() throws IOException {
		String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
		String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
		LoginPage login=new LoginPage(driver);
		login.enterUsername(usernamevalue).enterPassword(passwordvalue);
		home=login.clickLogin();
		news=home.clickMnanageNewsInfo();
		String newsValue=ExcelUtility.readStringData(0, 0, "News");
		news.clickNewManageNews().enterNews(newsValue).clickSave();
		String expected="Enter News Informations";
		String actual=news.getTextNews();
		Assert.assertEquals(actual, expected,Constant.ABLETOADDNEWSERROR);
		

		
		
	

	}

}
