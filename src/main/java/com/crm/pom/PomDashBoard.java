package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PomDashBoard {
  public static WebDriver driver;
	
	@FindBy(xpath = "//p[text()='Assign Leave']")
	private WebElement assignLeave;
	
	@FindBy(xpath = "//p[text()='Leave List']")
	private WebElement leaveList;
	
	@FindBy(xpath = "//p[text()='Timesheets']")
	private WebElement timesheets;
	
	@FindBy(xpath = "//p[text()='Apply Leave']")
	private WebElement applyLeave;
	
	@FindBy(xpath ="//p[text()='My Leave']")
	private WebElement myLeave;
	
	@FindBy(xpath = "//p[text()='My Timesheet']")
	private WebElement myTimesheets;
	
	public PomDashBoard() {
	 PageFactory.initElements(driver, this);
	}
	
	public WebElement assignLeave()
	{
		return assignLeave;
	}
	
	public WebElement  timeSheets()
	{
		return timesheets;
	}
	
	public WebElement  applyLeave()
	{
		return applyLeave;
	}
	
	public WebElement  myLeave()
	{
		return myLeave;
	}
	
	public WebElement  myTimesheets()
	{
		return myTimesheets;
	}
	
	public WebElement  leaveList()
	{
		return leaveList;
	}
	
}
