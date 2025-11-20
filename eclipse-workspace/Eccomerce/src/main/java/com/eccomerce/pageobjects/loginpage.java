package com.eccomerce.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ecommerce.actiondriver.Action;

public class loginpage {
	
	
	WebDriver driver;
	Action action;
	

	public loginpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		this.action=new Action(driver);
	}
	
	
	


	@FindBy(xpath="//input[@id='username']")
	WebElement username;
	
	
	@FindBy(xpath="//input[@name='password']")
	WebElement password;
	
	@FindBy(xpath="//input[@name='login']")
	WebElement loginbtn;
	
	@FindBy(xpath="//ul[@class='woocommerce-error']")
	WebElement loginerror;
	
	@FindBy(xpath="//*[@id=\"page-36\"]/div/div[1]/div/p[1]")
	WebElement welcomemsg;
	
	
	
	
	public boolean login(String user, String pass) {
        try {
            action.sendkeys(username, user);
            action.sendkeys(password, pass);
            action.click(driver, loginbtn);

            // wait & check for successful login or error
            if (action.isDisplayed(driver, welcomemsg)) {
                return true;   // login successful
            } else if (action.isDisplayed(driver, loginerror)) {
                return false;  // login failed
            }
        } catch (Exception e) {
            System.out.println("Login failed due to exception: " + e.getMessage());
        }
        return false;
    }	
	public String getErrorMessage()
	{
        return loginerror.getText();
    }
	
	
	

}
