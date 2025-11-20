package com.ecommerce.testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.eccomerce.pageobjects.homepage;
import com.eccomerce.pageobjects.loginpage;
import com.eccomerce.pageobjects.registrationpage;
import com.ecommerce.actiondriver.Action;
import com.ecommerce.base.base;

public class loginpageTest extends base{
	
	
	WebDriver driver;
	loginpage login;
	registrationpage reg;
	
	
	@BeforeMethod
    public void setup() {
        driver = loadconfig();
        driver = launchapp();
        login = new loginpage(driver);
        reg=new registrationpage(driver);
    }
	
	@BeforeMethod
	public void zlickmyaccounts()
	{
		reg.clickmyaccount();
	}
	
	
	@Test(description = "Verify login with valid credentials")
    public void testValidLogin() {
        boolean result = login.login("shoaib@test.com", "9954602263Sh@");
        Assert.assertTrue(result, "Valid login failed!");
    }
	
	
	
	   @Test(description = "Verify login with invalid username and valid password ")
	   public void testInvalidUsername()
	   {
		boolean result=login.login("shoaib@123.com", "9954602263Sh@");
	  	Assert.assertFalse(result, "Login passed with invalid username");
	   }
    
	    @Test(description = "Verify login with valid username and invalid password")
	    public void testInvalidPassword() {
	        boolean result = login.login("shoaib@test.com", "12457863874");
	        Assert.assertFalse(result, "Login passed with invalid password!");
	        login.getErrorMessage();
	    }

	    @Test(description = "Verify login with invalid username and invalid password")
	    public void testInvalidLogin() {
	        boolean result = login.login("shoaib@123.com", "12457863874");
	        Assert.assertFalse(result, "Login passed with invalid credentials!");
	    }

	    @Test(description = "Verify login with empty username and password")
	    public void testEmptyCredentials() {
	        boolean result = login.login("", "");
	        Assert.assertFalse(result, "Login passed with empty credentials!");
	    }

	    @Test(description = "Verify login with empty username only")
	    public void testEmptyUsername() {
	        boolean result = login.login("", "9954602263Sh");
	        Assert.assertFalse(result, "Login passed with empty username!");
	    }

	    @Test(description = "Verify login with empty password only")
	    public void testEmptyPassword() {
	        boolean result = login.login("shoaib@test.com", "");
	        Assert.assertFalse(result, "Login passed with empty password!");
	    }
	
	
	@AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();  // close browser after each test
        }
    }
	
	
	
	
	
	
	

}
