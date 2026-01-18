package assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base.BaseTest;

public class ReadDropdownValue extends BaseTest {

	@Test(groups = {"sanity"})
    public void readDropdownValues() {

        login();
        driver.findElement(By.linkText("Digital downloads")).click();

        List<WebElement> options =
                driver.findElements(By.tagName("option"));

        for (WebElement opt : options) {
            System.out.println(opt.getText());
        }

        logout();
	}
}
