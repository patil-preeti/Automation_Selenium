package Assertion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertMyntraEx {
	
	@Test
	public void main() throws InterruptedException
	{
		String expected_url="https://www.myntra.com/";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(expected_url);
		SoftAssert soft=new SoftAssert();
		soft.assertEquals(driver.getCurrentUrl(), expected_url,"i am not in my targeted page");
		Actions act=new Actions(driver);
		WebElement men=driver.findElement(By.xpath("//a[text()='Men' and @data-reactid='21']"));
		act.moveToElement(men).perform();
		WebElement jacket=driver.findElement(By.xpath("//a[text()='Jackets' and @data-reactid='41']"));
		soft.assertTrue(jacket.isDisplayed(),"jacket is not displed");
		Thread.sleep(2000);
		System.out.println("jacket is displed");
		driver.close();
		soft.assertAll();
		
	}

}
