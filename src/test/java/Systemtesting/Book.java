package Systemtesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Book {
	
	 @Test(groups = "integration")
		public void tc_009() throws InterruptedException
		{
			 System.out.println("tc_009");
			 WebDriver driver=new ChromeDriver();
			 Thread.sleep(2000);
			 driver.quit();
			
		}
		 

		 @Test(groups = "smoke")
		public void tc_0010() throws InterruptedException
		{
			System.out.println("tc_0010");
			 WebDriver driver=new ChromeDriver();
			 Thread.sleep(2000);
			 driver.quit();
		}


}
