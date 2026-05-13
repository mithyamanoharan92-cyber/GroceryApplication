package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import constant.Constant;
import mainproject.BaseClass;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends BaseClass {
	HomePage home;
	@Test(priority=1,description="User Is Trying To Login With valid Credentials",groups= {"smoke"})
	public void verifyLoginWithValidCredentials() throws IOException {
		String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
		String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
		LoginPage login=new LoginPage(driver);
		login.enterUsername(usernamevalue).enterPassword(passwordvalue);
		home=login.clickLogin();
		boolean dashboardDisplayed=login.isdashboardDisplayed();
		Assert.assertTrue(dashboardDisplayed,Constant.VALIDCREDENTIALERROR);
	
		
	}
	@Test(priority=2,description="User Is Trying To Login With Invalid Username",retryAnalyzer=retry.Retry.class)
	public void verifyLoginWithInvalidUsername() throws IOException {
		String usernamevalue=ExcelUtility.readStringData(1, 0, "LoginPage");
		String passwordvalue=ExcelUtility.readStringData(1, 1, "LoginPage");
		LoginPage login=new LoginPage(driver);
		login.enterUsername(usernamevalue).enterPassword(passwordvalue).clickLogin();
		String expected="7rmart supermarket";
		String actual=login.getHeadingText();
		Assert.assertEquals(actual, expected,Constant.INVALIDUSERERROR);
		
		
	}
	@Test(priority=3,description="User Is Trying To Login With Invalid Password")
	public void verifyLoginWithIvalidPassword() throws IOException {
		String usernamevalue=ExcelUtility.readStringData(2, 0, "LoginPage");
		String passwordvalue=ExcelUtility.readStringData(2, 1, "LoginPage");
		LoginPage login=new LoginPage(driver);
		login.enterUsername(usernamevalue).enterPassword(passwordvalue).clickLogin();
		String expected="7rmart supermarket";
		String actual=login.getHeadingText();
		Assert.assertEquals(actual, expected,Constant.INVALIDPASSWORDERROR);
		
	}
	@Test(description="User Is Trying To Login With Invalid Credentials",groups= {"smoke"},dataProvider="loginProvider")
	public void verifyLoginWithInvalidCredentials(String usernamevalue,String passwordvalue) throws IOException {
		//String usernamevalue=ExcelUtility.readStringData(3, 0, "LoginPage");
		//String passwordvalue=ExcelUtility.readStringData(3, 1, "LoginPage");
		LoginPage login=new LoginPage(driver);
		login.enterUsername(usernamevalue).enterPassword(passwordvalue).clickLogin();
		String expected="7rmart supermarket";
		String actual=login.getHeadingText();
		Assert.assertEquals(actual, expected,Constant.INVALIDCREDENTIALERROR);
	}
	@DataProvider(name = "loginProvider")
	public Object[][] getDataFromDataProvider() throws IOException {

	return new Object[][] { new Object[] { "admin", "admin22" }, new Object[] { "admin123", "123" },
	// new Object[] {ExcelUtility.getStringData(3,
	// 0,"Login"),ExcelUtility.getStringData(3,1 ,"Login")}
	
	};
	}
	

}
