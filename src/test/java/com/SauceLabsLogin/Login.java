package com.SauceLabsLogin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login {
	WebDriver driver;
	public Login (WebDriver driver)
	{
		this.driver= driver;
	}
	@FindBy (id= "user-name")
	WebElement username;
	
	@FindBy (name= "password")
	WebElement password;
	
	@FindBy (xpath= "/html/body/div/div/div[2]/div[1]/div/div/form/input")
	WebElement loginbtn;
	
	public void login_SauceLabs(String uname, String pass)
	{
		username.sendKeys(uname);
		password.sendKeys(pass);
		loginbtn.click();
	}

}
