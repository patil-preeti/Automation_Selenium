package TestCase;

import static org.testng.Assert.fail;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.base.HomePageBase;

@Listeners(com.crm.listeners.WithScreenShot.class)
public class Home extends HomePageBase{

	
	@Test
	public void  tc_001()
	{
		Reporter.log("I am tc_001", true);
		fail();
	}
}
