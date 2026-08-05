package com.qa.opencart.tests;

import static org.testng.Assert.assertEquals;
import static com.qa.opencart.constants.AppConstants.*;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.qa.opencart.pages.LoginPage;
import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;

public class LoginPageTest extends BaseTest{
	
	@Test
	public void loginPageTitleTest() {
		String acctTitle = loginPage.getLoginPageTitle();
		Assert.assertEquals(acctTitle, LOGIN_PAGE_TITLE, "Fail TC1 title doesn't match");
	}
	
	@Test
	public void loginPageurlTest() {
		Assert.assertTrue(loginPage.getLoginPageURL().contains(LOGIN_PAGE_FRACTION_URL));
	}
	
	@Test
	public void loginPageforgottonpwdlinkTest() {
		Assert.assertTrue(loginPage.isForgotpasswordlinkpresent());
	}
	
	@Test
	
	public void loginTest() {
	String Acctpagetitle= 	loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	
	Assert.assertEquals(Acctpagetitle, HOME_PAGE_TITLE);
		
	}
}