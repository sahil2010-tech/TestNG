package com.crm.Listeners;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;


import CrossBrowserTesting.DWSBaseClass;

public class TakingScreenshotOfDWSDefect extends DWSBaseClass implements ITestListener {

		@Override
		public void onTestStart(ITestResult result) {
		System.out.println("onTestStart");
		}

		@Override
		public void onTestSuccess(ITestResult result) {
			System.out.println("onTestSuccess");
		}

		@Override
		public void onTestFailure(ITestResult result){
			System.out.println("onTestFailure");
			try {
				Thread.sleep(2000);
			} catch (Exception e) {
				e.printStackTrace();
			}
			TakesScreenshot ts = (TakesScreenshot) driver;
			String date = LocalDateTime.now().toString().replaceAll(":", "-");
			String dynDate = "TestCase"+date;
			File from = ts.getScreenshotAs(OutputType.FILE);
			File to = new File(".\\src\\main\\resources\\Screenshot"+dynDate+".png");
			try {
				FileHandler.copy(from, to);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}

		@Override
		public void onTestSkipped(ITestResult result) {
		System.out.println("onTestFailure");
		}

		@Override
		public void onStart(ITestContext context) {
	    System.out.println("onStart");
		}

		@Override
		public void onFinish(ITestContext context) {
			System.out.println("onFinish");	
	}
	
}
