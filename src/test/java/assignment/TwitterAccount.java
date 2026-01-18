package assignment;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.WindowUtils;

public class TwitterAccount extends BaseTest {

	  @Test(groups = {"regression"})
	    public void twitterAccountCreation() {

	        login();
	        driver.findElement(By.linkText("Twitter")).click();

	        WindowUtils.closeChildWindows(driver);
	        logout();
	    }
}
