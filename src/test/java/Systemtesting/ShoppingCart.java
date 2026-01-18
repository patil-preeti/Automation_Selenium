package Systemtesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ShoppingCart {
	 @Test(groups = "integration")
		public void tc_014() throws InterruptedException
		{
			 System.out.println("tc_014");
			 WebDriver driver=new ChromeDriver();
			 Thread.sleep(2000);
			 driver.quit();
			
		}
		 

		 @Test(groups = "smoke")
		public void tc_015() throws InterruptedException
		{
			System.out.println("tc_015");
			 WebDriver driver=new ChromeDriver();
			 Thread.sleep(2000);
			 driver.quit();
		}


}
