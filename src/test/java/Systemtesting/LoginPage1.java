package Systemtesting;

import org.testng.annotations.Test;

public class LoginPage1 {
	//example of group execution
	
	 @Test(groups = "smoke")
		public void tc_001()
		{
			System.out.println("tc_001");
		}
		 

		 @Test(groups = "integration")
		public void tc_002()
		{
			System.out.println("tc_002");
		}
		 

		 @Test(groups = "smoke")
		public void tc_003()
		{
			System.out.println("tc_003");
		}
		
}
