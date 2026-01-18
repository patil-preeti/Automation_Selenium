package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestAnnotations {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		
	}
	
	
	@Test
	public void main1() {
		System.out.println("main1");
		main2();
	}
	
	@Test
	public void main2()
	{
		System.out.println("main2");
	}
	
}
