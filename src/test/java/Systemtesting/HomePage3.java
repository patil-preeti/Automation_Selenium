package Systemtesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HomePage3 {
	
	 @Test(groups = "smoke")
		public void tc_006() throws InterruptedException
		{
			System.out.println("tc_006");
			 WebDriver driver=new ChromeDriver();
			 Thread.sleep(2000);
			 driver.quit();
		}
		 

		 @Test(groups = "integration")
		public void tc_007() throws InterruptedException
		{
			System.out.println("tc_007");
			 WebDriver driver=new ChromeDriver();
			 Thread.sleep(2000);
			 driver.quit();
		}
		 

		 @Test(groups = "smoke")
		public void tc_008() throws InterruptedException
		{
			System.out.println("tc_008");
			 WebDriver driver=new ChromeDriver();
			 Thread.sleep(2000);
			 driver.quit();
		}
}
