package assignment;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import utilityClass.DwsBase;

public class TestCase1_GiftCard extends DwsBase {
	
	@Test(groups= {"smoke"})
	public void giftCardTest()
	{
		login();
		
		 driver.findElement(By.linkText("$25 Virtual Gift Card")).click();
	        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("John");
	        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("john@gmail.com");
	        driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
	        driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");
	        driver.findElement(By.id("add-to-cart-button-2")).click();

	        logout();
		
	}
	
	
	
	

}
