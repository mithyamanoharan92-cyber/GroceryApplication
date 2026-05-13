package testscripts;

import java.io.IOException;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import mainproject.BaseClass;
import pages.AdminUsersPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageContactPage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;
import utilities.RandonDataUtility;

public class HomeTest extends BaseClass{
	HomePage home;
	AdminUsersPage admin;
	ManageContactPage manage;
	ManageNewsPage news;
	
	@Test(description="User Is Trying To Sucessfully Logout")
	public void verifyUserIsAbleToSucessfullyLogOut() throws IOException {
		String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
		String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
		LoginPage login=new LoginPage(driver);
		login.enterUsername(usernamevalue).enterPassword(passwordvalue);
		home=login.clickLogin();
		home.clickAdmin();
		login=home.clickLogout();
		String expected="7rmart supermarket";
		String actual=login.getHeadingText();
		Assert.assertEquals(actual, expected,Constant.UNABLETOLOGOUTERROR);
		
}

	@Test(description="User Is Trying To Click AdminUser MoreInfo")
	
	public void verifyUserIsAbletoclickAdminUsersMoreInfo() throws IOException {
	String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
	String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
	LoginPage login=new LoginPage(driver);
	login.enterUsername(usernamevalue).enterPassword(passwordvalue);
	home=login.clickLogin();
	admin=home.clickAdminUsers();
	boolean  headingTextadminusers=home.isadminusersDisplayed();
	Assert.assertTrue(headingTextadminusers,Constant.ABLETOCLICKADMINUSERMOREINFOERROR);
		
	}
	@Test(description="User Is Trying to Click ManageContact More Info")
	public void verifyUserIsAbleToClickManageContactmoreInfo() throws IOException {
		String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
		String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
		LoginPage login=new LoginPage(driver);
		login.enterUsername(usernamevalue).enterPassword(passwordvalue);
		home=login.clickLogin();
		manage=home.manageContactInfo();
		String expected="Contact Us";
		String actual=home.getHeadingText();
		Assert.assertEquals(actual, expected,Constant.MANAGECONTACTMOREINFOERROR);
		

	}
	@Test(description="User Is Trying to Click News More Info")
	public void verifyUserIsAbleToClickManageNewsMoreInfo() throws IOException {
		String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
		String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
		LoginPage login=new LoginPage(driver);
		login.enterUsername(usernamevalue).enterPassword(passwordvalue);
		home=login.clickLogin();
		news=home.clickMnanageNewsInfo();
		String expected="Manage News";
		String actual=home.getTextofManageNews();
		Assert.assertEquals(actual, expected,Constant.MANAGENEWSERROR);
		
		
		
	}
}
