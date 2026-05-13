package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import mainproject.BaseClass;
import pages.AdminUsersPage;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;
import utilities.RandonDataUtility;

public class AdminUsersTest extends BaseClass{
	HomePage home;
	AdminUsersPage admin;
	@Test(description="User Is Trying To Add New Admin")
	public void verifywhetherUserIsAbleToAddNewAdmin() throws IOException {
		String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
		String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
		LoginPage login=new LoginPage(driver);
		login.enterUsername(usernamevalue).enterPassword(passwordvalue);
		home=login.clickLogin();
		admin=home.clickAdminUsers();
		RandonDataUtility randomdata=new RandonDataUtility();
		String usernameval=randomdata.randomUsername();
		String passwordval=randomdata.randomPassword();
		admin.addNewAdminUsers().enterUsername(usernameval).enterPassword(passwordval).Enterdropdownvalue().clickSave();
		String expected="Admin Users";
		String actual=admin.getHeadingText();
		Assert.assertEquals(actual, expected,Constant.ADDNEWUSERERROR);
		
		
		
	}
	@Test(description="User Is Trying To Search The Newly Added User")
	public void verifywhetherUserIsAbletoSearchTheNewlyaddedUser() throws IOException {
		String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
		String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
		LoginPage login=new LoginPage(driver);
		login.enterUsername(usernamevalue).enterPassword(passwordvalue);
		home=login.clickLogin();
		admin=home.clickAdminUsers();
		RandonDataUtility randomdata=new RandonDataUtility();
		String usernameval=randomdata.randomUsername();
		admin.buttonsearch().searchUsername(usernameval).searchUsertype().submitSearch();
		String expected="Search Admin Users";
		String actual=admin.getHeadingTextSearch();
		Assert.assertEquals(actual, expected,Constant.SEARCHNEWLYADDEDUSERERROR);
		
		
	}

}
