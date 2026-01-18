package com.crm.listeners;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.crm.base.HomePageBase;

public class WithScreenShot extends HomePageBase implements ITestListener{

		public void onTestStart(ITestResult result)
		{
			String name=result.getMethod().getMethodName();
			Reporter.log(name+"is onTestStart", true);
		}
		
		public void onTestFailure(ITestResult result)
		{
			String name=result.getMethod().getMethodName();
			Reporter.log(name+"is onTestFailure", true);
			
			TakesScreenshot ts=(TakesScreenshot)driver;
			try
			{
				
				Thread.sleep(10000);
				
			}catch(InterruptedException e)
			{
				e.printStackTrace();
			}
			
			File from=ts.getScreenshotAs(OutputType.FILE);
			File to=new File(".\\src\\test\\resources\\Screenshot\\home.png");
			
			try {
				FileHandler.copy(from, to);
			}catch (IOException e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
		}
		
		@Override
		public void onTestSkipped(ITestResult result) {
			String name=result.getMethod().getMethodName();
			Reporter.log(name+"onTestSkipped"+true);
		}

		@Override
		public void onStart(ITestContext context) {
			Reporter.log("onStart"+true);
		}

		@Override
		public void onFinish(ITestContext context) {
			Reporter.log("onFinish"+true);
		}
		
}
