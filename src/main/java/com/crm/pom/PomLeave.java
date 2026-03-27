package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PomLeave {

	public static WebDriver driver;
	
	@FindBy(xpath = "//span[text()='Leave']")
	private WebElement leave;
	
	public PomLeave() {
        PageFactory.initElements(driver, this);
	}
	
	public WebElement leaveModule()
	{
		return leave;
	}
}
