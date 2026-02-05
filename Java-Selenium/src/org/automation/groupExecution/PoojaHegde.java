package org.automation.groupExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class PoojaHegde 
{
	@Test(groups = {"Bollywood","Tollywood","PanIndia"})
	public void launchPoojaHegde()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://en.wikipedia.org/wiki/Pooja_Hegde");
	}
}
