package com.amazon.pageobject;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.amazon.base.BaseClass;

public class DetailPage extends BaseClass {
	
	
	public DetailPage() {
	PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="(//span[@class='a-size-medium a-color-base a-text-normal'])[1]")
	WebElement mobilenames;
	
	@FindBy(xpath="//span[@class='a-button a-button-oneclick a-button-icon onml-buy-now-button']")
	WebElement buynow;
	
	public CheckOut mobilename() {
     mobilenames.click();
     Set<String> windowHandles = driver.getWindowHandles();
     Iterator<String> it = windowHandles.iterator();
     String parwinid = it.next();
     String chlidwid = it.next();
     driver.switchTo().window(chlidwid);
		buynow.click();
		return new CheckOut();


}
	

}
