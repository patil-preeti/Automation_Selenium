package chronologicalorder;

import static org.testng.Assert.fail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import utilityClass.DwsBase;

public class TestCaseWithBaseClass extends DwsBase {

	@Test
	public void main1()
	{
		String passData="jwellery";
		WebElement searchField=driver.findElement(By.id("small-searchterms"));
		searchField.sendKeys(passData);
		
		if(passData.equals(searchField.getAttribute("value")))
		{
			System.out.println("data is successfully passed");
		}
		else
		{
			postCondition();
			fail("data is not present and testCase failed");
		}
	}
}
