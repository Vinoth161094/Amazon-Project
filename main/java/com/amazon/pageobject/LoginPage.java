package com.amazon.pageobject;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.amazon.base.BaseClass;

public class LoginPage extends BaseClass{
	
	
	public LoginPage() {
	PageFactory.initElements(driver, this);
	}
	
	@FindBy(id ="nav-link-accountList-nav-line-1")
	WebElement signup;
	
	
	@FindBy(name = "email")
	WebElement username;
	
	@FindBy(name = "password")
	WebElement password;
	
	@FindBy(xpath = "//input[@class='a-button-input']")
	WebElement continuebutton;

	@FindBy(id = "signInSubmit")
	WebElement signinbutton;

	
	
	public String validatetitle() {
		return driver.getTitle();
	}
	
	public HomePage Login(String un, String pwd) {
		signup.click();
		username.sendKeys(un);
		continuebutton.click();
		password.sendKeys(pwd);
		signinbutton.click();
		return new HomePage();
		
	}
	

}
