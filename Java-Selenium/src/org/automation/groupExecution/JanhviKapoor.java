package org.automation.groupExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class JanhviKapoor 
{
	@Test(groups = {"Tollywood","Bollywood"})
	public void launchJanhviKapoor()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://en.wikipedia.org/wiki/Janhvi_Kapoor");
	}
}
