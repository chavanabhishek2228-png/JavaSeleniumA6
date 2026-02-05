package org.seleniumTest;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LunchingBrowserAndNavigating 
{
	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("file:///C:/Users/HP/Downloads/Assign%20(1).html");
		driver.findElement(By.xpath("//button[text()='Click Me']")).click();
		Set<String> window = driver.getWindowHandles();
		for(String obj:window)
		{
			driver.switchTo().window(obj);
			String url = driver.getCurrentUrl();
			if(url.equals("https://www.swiggy.com/") || url.equals("https://www.zomato.com/"))
			 {
				driver.manage().window().maximize();
				driver.close();
				System.out.println("The "+url+" is closed.");
			 }
		}
	}
}
