package DDT;

import java.io.IOException;

import org.testng.annotations.Test;

import com.crm.FileUtility.ReadFromProperties;

public class FromProperties1 {
@Test
	public void main() throws IOException
	{
		String browser=ReadFromProperties.readProperties("browser");
		System.out.println(browser);
		
		String url=ReadFromProperties.readProperties("url");
		System.out.println(url);
		
		String username=ReadFromProperties.readProperties("username");
		System.out.println(username);
		
		String password=ReadFromProperties.readProperties("password");
		System.out.println(password);
		
	}
}
