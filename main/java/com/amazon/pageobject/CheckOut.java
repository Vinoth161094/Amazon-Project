package com.amazon.pageobject;

import org.json.simple.JSONObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.amazon.base.BaseClass;
import com.amazon.util.json_data;

public class CheckOut extends BaseClass {
	
	json_data js = new json_data();

	public CheckOut() {
	PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(name="address-ui-widgets-countryCode")
	WebElement country;
	
	@FindBy(id="address-ui-widgets-enterAddressFullName")
	WebElement fname;

	@FindBy(id="address-ui-widgets-enterAddressLine1")
	WebElement address;
	
	@FindBy(id="address-ui-widgets-enterAddressCity")
	WebElement citys;
	
	@FindBy(id="address-ui-widgets-enterAddressStateOrRegion")
	WebElement states;

	
	@FindBy(id="address-ui-widgets-enterAddressPostalCode")
	WebElement pc;


	@FindBy(id="address-ui-widgets-enterAddressPhoneNumber")
	WebElement phonen;

	
	public String validatetitle() {
		return driver.getTitle();
	}

	
	public void checkoutdetails(String filename, int i) {
		JSONObject jobj = js.getdatafile(filename, i);
		System.out.println(jobj);
		String fn = jobj.get("Firstname").toString();
		String city = jobj.get("City").toString();
		String state = jobj.get("State").toString();
		String adress = jobj.get("Address").toString();
		String pincode = jobj.get("Pincode").toString();
		String phone = jobj.get("Phone").toString();

		Select s = new Select(country);
		s.selectByVisibleText("India");
		fname.sendKeys(fn);
		citys.sendKeys(city);
		states.sendKeys(state);
		address.sendKeys(adress);
		pc.sendKeys(pincode);
		phonen.sendKeys(phone);


}
}