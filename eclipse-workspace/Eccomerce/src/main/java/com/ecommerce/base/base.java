package com.ecommerce.base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.ecommerce.actiondriver.Action;

import io.github.bonigarcia.wdm.WebDriverManager;

public class base{
	public static Properties prop;
	public static WebDriver driver;
	public static Action action;
	
	public WebDriver loadconfig()
	{
		try
		{
			prop=new Properties();
			FileInputStream ip=new FileInputStream(
		    System.getProperty("user.dir") + "\\configuration\\config.properties"
			);
		    prop.load(ip);
			System.out.println("driver"+driver);
			
			
		}catch(FileNotFoundException e)
		{
			e.printStackTrace();
		}catch (IOException e)
		{
			e.printStackTrace();
		}
		return driver;
	}
	public WebDriver launchapp()
	{
		WebDriverManager.chromedriver().setup();
		String browsername=prop.getProperty("browser");
		
		if(browsername.contains("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(browsername.contains("FireFox"))
		{
			driver=new FirefoxDriver();
		}
		else
		{
			System.out.println("please choose browser only chrome or firefox");
		}
		/*
		 * driver.manage().window().maximize();
		 * driver.manage().timeouts().implicitlyWait(Integer.parseInt(prop.getProperty(
		 * "implicitlywait")),TimeUnit.SECONDS)
		 */
		 action = new Action(driver);
	     action.implicitWait(driver, 40);
	     action.pageLoadTimeOut(driver, 30);
	     action.launchUrl(driver, prop.getProperty("url"));
		return driver;
	     
	     
	}
	
	

}
