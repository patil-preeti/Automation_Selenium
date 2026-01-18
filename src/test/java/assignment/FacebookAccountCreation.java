package assignment;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.WindowUtils;

public class FacebookAccountCreation extends BaseTest {
	
	@Test(groups = {"regression"})
	public void facebookTest() {

	    login();
	    driver.findElement(By.linkText("Facebook")).click();

	    WindowUtils.closeChildWindows(driver);
	    logout();
	}

}
