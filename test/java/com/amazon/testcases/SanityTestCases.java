package com.amazon.testcases;

import java.lang.System.Logger;

import org.apache.logging.log4j.LogManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.amazon.base.BaseClass;
import com.amazon.pageobject.CheckOut;
import com.amazon.pageobject.DetailPage;
import com.amazon.pageobject.HomePage;
import com.amazon.pageobject.LoginPage;
import com.amazon.util.XlxReader;
import com.relevantcodes.extentreports.ExtentReports;

import io.restassured.RestAssured;
import io.restassured.response.Response;


public class SanityTestCases extends BaseClass {
	
//	public static final Logger	log =(Logger) LogManager.getLogger(SanityTestCases.class);
	LoginPage login;
	HomePage home;
	DetailPage detail;
	CheckOut cartp;
XlxReader reader = new XlxReader(".\\\\Excel\\\\AmazonDetails.xlsx");
	

	
	public SanityTestCases() {
		super();
	}
	
	@BeforeMethod
	public void setup() {
		intilzation();
		login = new LoginPage();
        detail = new DetailPage();
        cartp = new CheckOut();
	}
	

	@Test(priority = 1, enabled =true)
	public void completejourney() {
//		((org.apache.logging.log4j.Logger) log).info("Test Cases Startrd :");
		String validatetitle = login.validatetitle();
		org.testng.Assert.assertEquals(validatetitle, "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
		 home = login.Login(prop.getProperty("username"), prop.getProperty("password"));
		 home.searchfleid(prop.getProperty("search"));
		 detail.mobilename();
		 String cartpagetitle = cartp.validatetitle();
		org.testng.Assert.assertEquals(cartpagetitle, "Select a delivery address");

		 cartp.checkoutdetails("testdata.json", 0);
	//	((org.apache.logging.log4j.Logger) log).info("Test Cases ended :");

		 Object token;
		RestAssured.given()
		.baseUri("url").when().get("requesturl").then().statusCode(200).log().all();

		Response response = RestAssured.get("tjtj");
		response.getStatusCode();
		
	}
	
	private RestAssured Bearer(Object token) {
		return null;
	}

	@AfterMethod
	public void teardown() {
		driver.quit();
	}

}
