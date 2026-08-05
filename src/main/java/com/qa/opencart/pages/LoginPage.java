package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class LoginPage {
	
	private WebDriver driver;
	
	private By email = By.id("input-email");
	private By password = By.id("input-password");
	private By loginBtn = By.xpath("//input[@value='Login']");
	private By forgotpwdlink = By.linkText("Forgotten Password");
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public String getLoginPageTitle()
	{
		String title = driver.getTitle();
	System.out.println("Page title : "+ title);
	return title;
	}
	
	public boolean isForgotpasswordlinkpresent() {
		
		boolean isforgotpasswordlnkpresent = driver.findElement(forgotpwdlink).isDisplayed();
		return isforgotpasswordlnkpresent;
		
	}
	
	public String getLoginPageURL() {
		String currenturl = driver.getCurrentUrl();
		System.out.println("CUrrent page url :" +currenturl );
		return currenturl;
	}
	
	public String doLogin(String username, String pwd) {
		
		driver.findElement(email).sendKeys(username);
		driver.findElement(password).sendKeys(pwd);
		driver.findElement(loginBtn).click();
		String acctpagetitle = driver.getTitle();
		return acctpagetitle;
		
	}
	
	public void doSelectFromDropDown(By locator, String option) {
		WebElement drpdwn = driver.findElement(locator);
		Select select = new Select(drpdwn);
		select.selectByVisibleText(option);
	}
	
	

}
