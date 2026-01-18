package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseTest {

	 public WebDriver driver;

	    @Parameters("browser")
	    @BeforeMethod
	    public void setUp(String browser) {

	        if (browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();
	        } 
	        else if (browser.equalsIgnoreCase("firefox")) {
	            driver = new FirefoxDriver();
	        } 
	        else {
	            driver = new EdgeDriver();
	        }

	        driver.manage().window().maximize();
	        driver.get("https://demowebshop.tricentis.com/");
	    }

	    public void login() {
	        driver.findElement(By.linkText("Log in")).click();
	        driver.findElement(By.id("Email")).sendKeys("test@gmail.com");
	        driver.findElement(By.id("Password")).sendKeys("test123");
	        driver.findElement(By.cssSelector("input[value='Log in']")).click();
	    }

	    public void logout() {
	        driver.findElement(By.linkText("Log out")).click();
	    }

	    @AfterMethod
	    public void tearDown() {
	        driver.quit();
	    }
	

}
