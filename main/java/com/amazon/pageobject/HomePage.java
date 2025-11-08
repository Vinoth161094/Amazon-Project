package com.amazon.pageobject;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.amazon.base.BaseClass;
import com.amazon.util.XlxReader;

public class HomePage extends BaseClass {
	XlxReader reader = new XlxReader(".\\\\Excel\\\\AmazonDetails.xlsx");

	public HomePage() {
	PageFactory.initElements(driver, this);
	}
	

	@FindBy(xpath ="//span[@class='a-size-medium a-color-base a-text-normal'")
	WebElement getalldata;

	@FindBy(id ="twotabsearchtextbox")
	WebElement search;
	
	
	@FindBy(id = "nav-search-submit-button")
	WebElement searchbutton;
	
	
	public DetailPage searchfleid(String sea) {
		search.sendKeys(sea);
		searchbutton.click();
		String text = getalldata.getText();
		System.out.println(text);
		
		return new DetailPage();

	}
	

}
