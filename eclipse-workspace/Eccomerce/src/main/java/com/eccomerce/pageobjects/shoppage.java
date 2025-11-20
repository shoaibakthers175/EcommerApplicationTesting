

package com.eccomerce.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ecommerce.actiondriver.Action;


public class shoppage {
	
	
	@FindBy(xpath="//span[@class='ui-slider-handle ui-corner-all ui-state-default'][1]")
	WebElement minRange;
	
	@FindBy(xpath="//span[@class='ui-slider-handle ui-corner-all ui-state-default'][2]")
	WebElement maxRange;
   
	
	WebDriver driver;
	
	

    Action action;

    // Constructor
    public shoppage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.action = new Action(driver); // initialize Action with driver
    }
	
	
	
}
