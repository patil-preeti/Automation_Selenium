package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginSecurity {
	@FindBy(name = "username")
	private WebElement username;
	
	@FindBy(css = "input[type='password']")
	private WebElement password;
	
	
	@FindBy(css = "input[type='password']")
	private WebElement login_button;
	
	public WebElement username()
	{
		return username;
	}
	
	public WebElement password()
	{
		return password;
	}
	
	public WebElement login_button()
	{
		return login_button;
		
	}
	
	public LoginSecurity(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

}
