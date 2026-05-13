package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import mainproject.BaseClass;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageContactPage;
import utilities.ExcelUtility;
import utilities.RandonDataUtility;

public class ManageContactTest extends BaseClass {
	HomePage home;
	ManageContactPage manage;

	@Test(description="User Is Trying To Click Action Button")
	public void verifyUserIsAbleToclickAction() throws IOException {
		String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
		String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
		LoginPage login=new LoginPage(driver);
		login.enterUsername(usernamevalue).enterPassword(passwordvalue);
		home=login.clickLogin();
		manage=home.manageContactInfo();
		RandonDataUtility randomdata=new RandonDataUtility();
		String phonenumberValue=randomdata.randomMobileNumber();
		String addressValue=ExcelUtility.readStringData(0, 0, "ContactInformations");
		manage.clickAction().enterPhoneNumber(phonenumberValue).enterAddress(addressValue).clickUpdateButton();
		boolean headTextContactInformation=manage.isheadTextContactInformation();
		Assert.assertTrue(headTextContactInformation,Constant.CLICKACTIONERROR);
	
		
		


	
		
		
		
	
		
		
		
		
	}

}
