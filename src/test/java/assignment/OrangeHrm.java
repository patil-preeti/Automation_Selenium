package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.crm.base.HomePageBase;

public class OrangeHrm extends HomePageBase{
	@Test
	public void addNewUser() throws InterruptedException
	{
		
		driver.findElement(By.xpath("//span[text()='Admin']/parent::a")).click();
		driver.findElement(By.xpath("(//button[@type='button'])[6]")).click();
		driver.findElement(By.xpath("(//div[@class='oxd-select-text oxd-select-text--active' ])[1]")).click();
		   Thread.sleep(2000);
		 Actions act=new Actions(driver);
		 act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();

		 
		 
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
		//name.sendKeys("manda user");
		Actions act2=new Actions(driver);
		act2.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
		act2.sendKeys(Keys.TAB).sendKeys("manda akhil ksdsfkoae").perform();
		
		 
		driver.findElement(By.xpath("(//input[contains(@class,'oxd-input')])[2]")).sendKeys("Alien123");
		  Thread.sleep(2000);
		  
		driver.findElement(By.xpath("(//div[@class='oxd-select-text oxd-select-text--active' ])[2]")).click();
		  Thread.sleep(2000);
		  Actions status=new Actions(driver);
		  status.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
        
        //driver.findElement(By.xpath("")).click();
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[3]"))
        .sendKeys("Alien1234!");
        Thread.sleep(2000);
        driver.findElement(By.xpath("(//label[contains(text(),'Confirm Password')]/following::input[1])"))
        .sendKeys("Alien1234!");
 
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        
        
       
	}

}
