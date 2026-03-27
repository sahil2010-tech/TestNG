package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PomAdmin {
  public static WebDriver driver;
	
	
	@FindBy(xpath = "//span[text()='Admin']")
	private WebElement adminModule;
	
	public PomAdmin() {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement admin()
	{
		return adminModule;
	}
}
