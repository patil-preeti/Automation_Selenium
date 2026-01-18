package assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.WindowUtils;

public class AllSocialMediaLinks extends BaseTest{

	@Test(groups = {"smoke"})
    public void allSocialLinksTest() {

        login();

        List<WebElement> socialLinks =
                driver.findElements(By.cssSelector(".follow-us a"));

        for (WebElement link : socialLinks) {
            link.click();
        }

        WindowUtils.closeChildWindows(driver);
        logout();
    }
}
