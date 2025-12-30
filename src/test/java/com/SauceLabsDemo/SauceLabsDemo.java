package com.SauceLabsDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.SauceLabsLogin.Login;

import Library.Reusability;
import Utility.Helper;

public class SauceLabsDemo {
	public WebDriver driver;
	@Test
	public void CheckValidUser()
	{
		WebDriver driver = Helper. startBrowser("Chrome", " https://www.saucedemo.com/");
		Reusability.capturedSceenShot(driver, "Step1. Login to Application");
		Login loginPageEasyCal= PageFactory.initElements(driver, Login.class);
		loginPageEasyCal.login_SauceLabs("standard_user" , "secret_sauce");
		
		Reusability.capturedSceenShot(driver, "Step2. Logout of the Application");

}
}
