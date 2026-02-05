package org.automation.alerthandling;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleChildWindowPopUp 
{
	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://omayo.blogspot.com/");
		String parentWindowId = driver.getWindowHandle();
		
		driver.findElement(By.linkText("Open a popup window")).click();
		Set<String> allWindowsId = driver.getWindowHandles();
		String expectedTitle = "New Window";
		for(String wi:allWindowsId)
		{
			driver.switchTo().window(wi);
			if(driver.getTitle().equals(expectedTitle))
			{
				break;
			}
		}
		driver.close();
		
	}
}
