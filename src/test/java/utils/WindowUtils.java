package utils;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WindowUtils {

	 public static void closeChildWindows(WebDriver driver) {
	        String parent = driver.getWindowHandle();
	        Set<String> all = driver.getWindowHandles();

	        for (String win : all) {
	            if (!win.equals(parent)) {
	                driver.switchTo().window(win);
	                driver.close();
	            }
	        }
	        driver.switchTo().window(parent);
	    }

}
