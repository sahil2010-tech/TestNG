package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PomPIM {

	public static WebDriver driver;
	
	@FindBy(xpath = "//span[text()='PIM']")
	private WebElement pim;
	
    public PomPIM() {
    PageFactory.initElements(driver, this);
    }
    
    public WebElement pimModule()
    {
    	return pim;
    }
}
