package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class OrangeHrmLoginElements {
	
//	Making variable as private for DataHiding and restricting direct access
		@FindBy(name = "username")
		private WebElement user;
		
		@FindBy(xpath = "//input[@name='password']")
		private WebElement pass;

		@FindBy(xpath = "//button[@type='submit']")
		private WebElement loginButton;
		
		public OrangeHrmLoginElements(WebDriver driver) {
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
