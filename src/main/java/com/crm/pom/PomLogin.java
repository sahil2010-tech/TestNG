package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PomLogin {

	@FindBy(name = "username")
	private WebElement user;
	
	@FindBy(xpath = "//input[@name='password']")
	private WebElement pass;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginButton;
	
	
	public PomLogin(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public WebElement username()
	{
		return user;
	}
	
	public WebElement password()
	{
		return pass;
	}
	
	public WebElement loginBtn()
	{
		return loginButton;
	}
}
