package com.ecommerce.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.eccomerce.pageobjects.homepage;
import com.eccomerce.pageobjects.loginpage;
import com.eccomerce.pageobjects.registrationpage;
import com.eccomerce.pageobjects.shoppage;
import com.ecommerce.base.base;

public class testcases extends base {
      
	
	 WebDriver driver;
	 homepage home;
	 shoppage shop;
	 registrationpage reg;
	 loginpage log;
	
	 
	 
	 
	 @BeforeMethod
	public void setup() {
        // initialize driver from base class
		driver=loadconfig();
		driver = launchapp();

		 home = new homepage(driver); 
		 shop=new shoppage(driver);
		 reg=new registrationpage(driver);
		 log= new loginpage(driver);
		 
    }
	 
	 @Test
	    public void verifyArrivalCount() {
		    
		    home.shoplink();
		    home.homelink();
	        home.countarrival();  // run the method
	    }
	 @Test
	 public void enterregistration()
	 {
		reg.clickmyaccount();
		reg.registraion(prop.getProperty("username"),prop.getProperty("password"));
	 }
	 @Test
	 public void emptyemailandvalidpassword()
	 {
		 reg.clickmyaccount();
		 reg.registraion(prop.getProperty("username"),prop.getProperty("password"));
		 reg.errormsgs();
	 }
	 @Test
	 public void validemailandemptypassword()
	 {
		 reg.clickmyaccount();
		 reg.registraion(prop.getProperty("username"),prop.getProperty("password"));
		 reg.errormsgs();
	 }
	 
	 
	  

	    @AfterMethod
	    public void tearDown() {
        driver.quit();
	    }
	
	 
	 
	
}
