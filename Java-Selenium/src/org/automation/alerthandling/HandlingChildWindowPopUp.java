package org.automation.alerthandling;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingChildWindowPopUp 
{
	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://retail.sbi.bank.in/retail/login.htm");
		//fetching parent window
		String parentWindowId = driver.getWindowHandle();
		driver.findElement(By.partialLinkText("CONTINUE TO LOGIN")).click();
		driver.findElement(By.partialLinkText("Forgot Username")).click();
		//Fetching all the window ids
		Set<String> allWindowId = driver.getWindowHandles();
		//removing parent window ids
		//so only child window id will be Available
		allWindowId.remove(parentWindowId);
		for( String childWindowId : allWindowId)
		{
			driver.switchTo().window(childWindowId);
		}
		driver.findElement(By.id("nextStep")).click();
	}
}
