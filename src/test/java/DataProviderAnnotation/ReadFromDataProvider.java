package DataProviderAnnotation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ReadFromDataProvider {

	@DataProvider
	public Object[][] orangeLogin()
	{
		Object[][] obj=new Object[3][2];
		obj[0][0]="Admin";
		obj[0][1]="Admin123";
		obj[1][0]="Alien";
		obj[1][1]="Alien123";
		obj[2][0]="Ghost";
		obj[2][1]="Ghost123";
		
		return obj;
	}
	
	
	@Test(dataProvider = "orangeLogin")
	public void main(String user,String pass) throws InterruptedException
	{
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys(user);
		driver.findElement(By.name("password")).sendKeys(pass);
		Thread.sleep(2000);
		driver.quit();
		
		
		
		
		
	}
}
