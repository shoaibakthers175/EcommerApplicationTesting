package com.eccomerce.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ecommerce.actiondriver.Action;
import com.ecommerce.base.base;

public class homepage extends base{
	
	WebDriver driver;
	Action action;
	
	@FindBy(xpath="//a[text()='Shop']")
	WebElement shopbtn;
	
	@FindBy(xpath="//a[text()='Home']")
	WebElement homebtn;
	
	@FindBy(xpath="//div[@class='themify_builder_sub_row clearfix gutter-default   sub_row_1-0-2']/div")
	List<WebElement> arrivalscroll;
	
	@FindBy(xpath="//img[@title='Selenium Ruby']")
	WebElement imglink;
	
	@FindBy(xpath="//button[text()='Add to basket']")
	WebElement addbasketbtn;
	
	@FindBy(xpath=" //div[@class='woocommerce-message']")
	WebElement addcartsucessful;
	
	@FindBy(xpath=" //span[@class='cartcontents']")
	WebElement menuitem;
	
	@FindBy(xpath=" //input[@id='coupon_code']")
	WebElement coupontext;
	
	@FindBy(xpath=" //input[@name='apply_coupon']")
	WebElement applycoupon;
	
	@FindBy(xpath=" //tr[@class='cart-discount coupon-krishnasakinala']")
	WebElement iscouponapplied;
	
	@FindBy(xpath="//img[@title='Thinking in HTML']")
	WebElement img2link;
	
	@FindBy(xpath="//ul[@class='woocommerce-error']")
	WebElement couponalert;
	
	@FindBy(xpath="//a[@title='Remove this item']")
	WebElement removebook;
	
	@FindBy(xpath="//div[@class='woocommerce-message']")
	WebElement removebookalert;
	
	@FindBy(xpath="//input[@class='input-text qty text']")
	WebElement upadtebookqn;
	
	@FindBy(xpath="//input[@name='update_cart']")
	WebElement upadtebasketbtn;
	
	@FindBy(xpath="//div[@class='woocommerce-message']")
	WebElement verifybasketupdate;
	
	@FindBy(xpath="//tr[@class='cart-subtotal']")
	WebElement subtotal;
	
	@FindBy(xpath="//*[@id=\"page-34\"]/div/div[1]/div[2]/div/table/tbody/tr[3]/td/strong/span")
	WebElement total;
	
	@FindBy(xpath="//a[@class='checkout-button button alt wc-forward']")
	WebElement checkoutbtn;
	
	@FindBy(xpath="//input[@id='billing_first_name']")
	WebElement firtsname;
	
	@FindBy(xpath="//input[@id='billing_last_name']")
	WebElement lastname;
	
	@FindBy(xpath="//input[@id='billing_first_name']")
	WebElement billingcompany;
	
	@FindBy(xpath="//input[@id='billing_email']")
	WebElement email;
	
	@FindBy(xpath="//input[@id='billing_phone']")
	WebElement phone;
	
	@FindBy(xpath="//div[@id='s2id_billing_country']")
	WebElement typeindia;
	
	
	@FindBy(xpath="//input[@id='billing_address_1']")
	WebElement address;
	
	@FindBy(xpath="//input[@id='billing_city']")
	WebElement city;
	
	@FindBy(xpath="//div[@id='s2id_billing_state' ]")
	WebElement typestate;
	
	
	@FindBy(xpath="//input[@id='billing_postcode']")
	WebElement postno;
	
	@FindBy(xpath="//input[@value='cod']")
	WebElement payment;
	
	@FindBy(xpath="//input[@name='woocommerce_checkout_place_order']")
	WebElement placeorderbtn;
	

	
	 public homepage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	        this.action = new Action(driver);
	    }
	
	
	public shoppage shoplink()
	{
	 action.click(driver, shopbtn);
	 return new shoppage(driver);
	}
	
	public homepage homelink()
	{
		action.click(driver, homebtn);
		return new homepage(driver);
	}
	public boolean countarrival() {
	   
	    action.scrollByVisibilityOfElement(driver, arrivalscroll.get(0));

	    if (arrivalscroll.size() == 3) {
	        System.out.println("The count of new arrivals is 3 - Test Passed");
	        return true;   
	    } else {
	        System.out.println("The count of new arrivals is " + arrivalscroll.size() + " - Test Failed");
	        return false;  
	    }
	}
	
	public boolean clickImage()
	
	{
		action.scrollByVisibilityOfElement(driver, arrivalscroll.get(0));
		action.click(driver, imglink);
		String actual=driver.getCurrentUrl();
	    String expected="https://practice.automationtesting.in/product/selenium-ruby/";
	    
	    if(actual.equals(expected))
	    {
	    	return true;
	    }
	    else
	    {
	    	return false;
	    }
	    
	}
	
	public boolean clickaddbasketbutton() {
	    try {
	        action.click(driver, addbasketbtn);
	        return action.isDisplayed(driver, addcartsucessful);
	    } catch (Exception e) {
	        System.out.println("Failed to add book to basket: " + e.getMessage());
	        return false;
	    }
	}

	
	public void book2lessthen450()
	{
		action.scrollByVisibilityOfElement(driver, arrivalscroll.get(0));
		action.click(driver, img2link);
		
	}
	
	public void clickpricemenuitem()
	{
		action.click(driver, menuitem);
	}
	
	public void applycoupon()
	{
		action.sendkeys(coupontext, "krishnasakinala");
	}
	
	public void applycouponbutton()
	{
		action.click(driver, applycoupon);
	}
     
	public boolean couponapplied()
	{
		boolean applied=action.isDisplayed(driver, iscouponapplied);
		
		return applied;
	}
	
	public boolean avoidcoupon()
	{
		boolean coupon=action.isDisplayed(driver, couponalert);
		System.out.println(couponalert.getText());
		return coupon;
	}
	
	public boolean removebooks()
	{
		try {
			action.click(driver, removebook);
	        return action.isDisplayed(driver, removebookalert);
	    } catch (Exception e) {
	        System.out.println("Failed to add book to basket: " + e.getMessage());
	        return false;
	    }
		
	}
	
	public void updatebooksquantity()
	{
		action.sendkeys(upadtebookqn, "3");
	}
	
	public void updatebasketbtn()
	{
		action.click(driver, upadtebasketbtn);
		
		action.isDisplayed(driver, verifybasketupdate);
		System.out.println(verifybasketupdate.getText());
	}
	
	public boolean totalprice()
	{
		String subtotalText = subtotal.getText();  // "Subtotal ₹1,500.00"

		subtotalText = subtotalText.replace("Subtotal", "").trim(); // "₹1,500.00"

		
		subtotalText = subtotalText.replaceAll("[^0-9.]", ""); // "1500.00"

		
		double subtotalValue = Double.parseDouble(subtotalText);	
	
		String totalText = total.getText();
		
		
		totalText = totalText.replaceAll("[^0-9.]", ""); 


		double totalValue = Double.parseDouble(totalText);
		
		
		if(totalValue>subtotalValue)
		{
			System.out.println("total amount is greater then subtotal");
			return true;
		}
		else
		{
			return false;
		}	

	}
	
	public void checkoutbtn()
	{
		action.click(driver, checkoutbtn);
	}
	
	
	public void enterBillingDetails()
	{
	   //first name
		
		action.sendkeys(firtsname, "shoaib");
		//lastname
		action.sendkeys(lastname,"akhter" );
		//company name
		action.sendkeys(billingcompany, "cts");
		//email
		action.sendkeys(email, "shoaib@test.com");
		//phone
		action.sendkeys(phone, "9954602263");
	
     	//country
		action.selectByValue(typeindia, "India");
		//address
		action.sendkeys(address, "sonari town ward no 5");
		//town
		action.sendkeys(city, "sonari");
		
		
		action.explicitWait(driver, typestate, Duration.ofSeconds(10));

		
		//select state'
		action.selectByVisibleText("Assam", typestate);

		//postcode
		action.sendkeys(postno, "785690");
		//payment method
		
		action.click(driver, payment);
		
		//placeorder
		action.click(driver, placeorderbtn);
	}
	


	
}
