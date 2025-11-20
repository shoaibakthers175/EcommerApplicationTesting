package com.eccomerce.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ecommerce.actiondriver.Action;

public class registrationpage {
	
	
	
	WebDriver driver;
	Action action;
	
	
	public registrationpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.action = new Action(driver);
    }
	
	
	@FindBy(xpath="//a[text()='My Account']")
	WebElement myaccountbtn;
	
	@FindBy(xpath="//input[@id='reg_email']")
	WebElement email;
	
	@FindBy(xpath="//input[@id='reg_password']")
	WebElement password;
	
	@FindBy(xpath="//input[@name='register']")
	WebElement regtbtn;
	
	@FindBy(xpath="//li[text()=' Please provide a valid email address.']")
	WebElement errormsg;
	
	
	public void clickmyaccount()
	{
		action.click(driver, myaccountbtn);
	}
	
	public void registraion(String emails,String pasw)
	{
		action.sendkeys(email, emails);
		action.sendkeys(password,pasw );
		action.click(driver, regtbtn);
		
	}
	public void errormsgs()
	{
		action.isDisplayed(driver, errormsg);
		System.out.println("The message is"+errormsg.getText());
	}
	

}
