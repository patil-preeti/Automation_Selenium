package Systemtesting;

import org.testng.annotations.Test;

public class HomePage1 {

	//Example of Group execution

	 @Test(groups = "integration")
	public void tc_004()
	{
		System.out.println("tc_004");
	}
	 

	 @Test(groups = "smoke")
	public void tc_005()
	{
		System.out.println("tc_005");
	}

}
