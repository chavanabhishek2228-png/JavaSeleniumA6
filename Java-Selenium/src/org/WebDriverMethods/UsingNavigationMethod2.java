package org.WebDriverMethods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNavigationMethod2 {

	public static void main(String[] args) throws MalformedURLException, InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		
		driver.navigate().to("https://www.zomato.com/pune");
		Thread.sleep(3000);
	    URL url=new URL("\"https://www.youtube.com/");
	    driver.navigate().to(url);
	}
}
