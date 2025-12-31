package com.crm.VeCare.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.VeCare.GenericLibrary.BaseClass;
import com.crm.VeCare.GenericLibrary.ListenerImplementation;

import ObjectRepository.HomePage;
@Listeners(ListenerImplementation.class)
public class Demo extends BaseClass{
	
	
	@Test
	public void create() {
		HomePage hp=new HomePage(driver);
		hp.getOrgelement().click();
		
	}

}
