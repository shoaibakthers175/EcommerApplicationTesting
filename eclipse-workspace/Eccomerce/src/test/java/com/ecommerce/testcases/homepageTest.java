package com.ecommerce.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.eccomerce.pageobjects.homepage;
import com.ecommerce.base.base;

public class homepageTest extends base {
    
    WebDriver driver;
    homepage home;

    @BeforeMethod
    public void setup() {
        driver = loadconfig();
        driver = launchapp();
        home = new homepage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();  // close browser after each test
        }
    }

    @Test(description = "Verify that the homepage shows exactly 3 arrivals")
    public void verifyArrivalCount() {
        home.shoplink();
        home.homelink();
        boolean result = home.countarrival();
        Assert.assertTrue(result, "Expected 3 arrivals on homepage, but count mismatched!");
    }

    @Test(description = "Verify navigation after clicking on an arrival image")
    public void verifyArrivalImageNavigation() {
        boolean navigationSuccess = home.clickImage();
        Assert.assertTrue(navigationSuccess, "Clicking arrival image did not navigate to correct product page!");
    }

    @Test(description = "Verify 'Add to Basket' functionality for a book")
    public void verifyAddToBasketFunctionality() {
        home.clickImage();
        boolean added = home.clickaddbasketbutton();
        Assert.assertTrue(added, "Book was not added to basket!");
    }

    @Test(description = "Verify applying coupon when basket value is valid")
    public void verifyCouponApplication() {
        home.clickImage();
        home.clickaddbasketbutton();
        home.clickpricemenuitem();
        home.applycoupon();
        home.applycouponbutton();
        Assert.assertTrue(home.couponapplied(), "Coupon was not applied successfully!");
    }

    @Test(description = "Verify coupon rejection for basket value less than 450")
    public void verifyCouponRejectionForLowValue() {
        home.book2lessthen450();
        home.clickaddbasketbutton();
        home.clickpricemenuitem();
        home.applycoupon();
        home.applycouponbutton();
        boolean rejected = home.avoidcoupon();
        Assert.assertTrue(rejected, "Coupon should not be applied for basket < 450!");
    }

    @Test(description = "Verify removing a book from the basket")
    public void verifyRemoveBook() {
        home.clickImage();
        home.clickaddbasketbutton();
        home.clickpricemenuitem();
        boolean removed = home.removebooks();
        Assert.assertTrue(removed, "Book was not removed from basket!");
    }

    @Test(description = "Verify updating quantity in basket updates total price")
    public void verifyUpdateBasket() {
        home.clickImage();
        home.clickaddbasketbutton();
        home.clickpricemenuitem();
        home.updatebooksquantity();
        home.updatebasketbtn();
        boolean updated = home.totalprice();
        Assert.assertTrue(updated, "Basket total did not update correctly after quantity change!");
    }

    @Test(description = "Verify that total price matches subtotal after basket update")
    public void verifyTotalAndSubtotalMatch() {
        home.clickImage();
        home.clickaddbasketbutton();
        home.clickpricemenuitem();
        home.updatebooksquantity();
        home.updatebasketbtn();
        boolean match = home.totalprice();  // assuming this checks subtotal vs total
        Assert.assertTrue(match, "Total price and Subtotal do not match!");
    }
    
    @Test
    public void verifybillingaddress()
    {
    	 home.clickImage();
         home.clickaddbasketbutton();
         home.clickpricemenuitem();
         home.updatebooksquantity();
         home.updatebasketbtn();
         home.checkoutbtn();
         home.enterBillingDetails();
    }
}
