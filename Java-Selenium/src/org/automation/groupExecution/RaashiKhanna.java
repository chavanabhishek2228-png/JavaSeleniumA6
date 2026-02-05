package org.automation.groupExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class RaashiKhanna 
{
	@Test(groups = {"Tollywood","Bollywood"})
	public void launchRaashiKhanna()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://en.wikipedia.org/wiki/Raashii_Khanna");
	}
}
