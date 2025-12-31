package com.crm.VeCare.GenericLibrary;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import ObjectRepository.HomePage;
import ObjectRepository.LoginPage;

public class BaseClass {
	public static WebDriver driver;
	SeleniumUtility sutil=new SeleniumUtility();
	Fileutility f=new Fileutility();
	@BeforeSuite
	public void databaseConnection() {
		Reporter.log("database connected successfully",true);
	}
	
	@BeforeTest
	public void launchBrowser() throws IOException {
		 driver=new ChromeDriver();
		sutil.maximizeBrowser(driver);
		sutil.implicitWait(driver);
		
		String URL = f.readDataFromProperty("url");
		sutil.navToApp(driver, URL);
		Reporter.log("browser launched and nav to VeCare",true);
		
	}
	
	@BeforeMethod
	public void loginToVeCare() throws IOException {
		String un = f.readDataFromProperty("username");
		String pw = f.readDataFromProperty("password");
	 LoginPage lp=new LoginPage(driver);
	 lp.loginToVeCare(driver, un, pw);
	}
	
	@AfterMethod
	public void logoutFromVeCare() {
		HomePage hp=new HomePage(driver);
		hp.logout(driver);
		Reporter.log("logged out successfully",true);
	}
	
	@AfterTest
	public void closeBrowser() {
		sutil.closeBrowser(driver);
	}
	
	@AfterSuite
	public void disconnectToDatabase() {
		Reporter.log("database disconnected successfully",true);
	}

}
