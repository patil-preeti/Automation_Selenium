package Systemtesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Computer {
	 @Test(groups = "smoke")
		public void tc_011() throws InterruptedException
		{
			System.out.println("tc_011");
			 WebDriver driver=new ChromeDriver();
			 Thread.sleep(2000);
			 driver.quit();
		}
		 

		 @Test(groups = "integration")
		public void tc_012() throws InterruptedException
		{
			System.out.println("tc_012");
			 WebDriver driver=new ChromeDriver();
			 Thread.sleep(2000);
			 driver.quit();
		}
		 

		 @Test(groups = "smoke")
		public void tc_013() throws InterruptedException
		{
			System.out.println("tc_013");
			 WebDriver driver=new ChromeDriver();
			 Thread.sleep(2000);
			 driver.quit();
		}

}
