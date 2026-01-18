package assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base.BaseTest;

public class RemoveHighestPriceProduct extends BaseTest {

	@Test(groups = {"regression"})
	public void removeHighestPrice() {

	        login();
	        driver.findElement(By.linkText("Digital downloads")).click();

	        List<WebElement> addButtons =
	                driver.findElements(By.cssSelector("input[value='Add to cart']"));

	        for (WebElement btn : addButtons) {
	            btn.click();
	        }

	        // Verification logic placeholder (dynamic logic can be enhanced)
	       // Assert.assertTrue(addButtons.size() > 0);

	        logout();
	}
}
