package org.automation.groupExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class KalyaniPriyadarshan 
{
	@Test(groups = {"Tollywood"})
	public void launchKalyaniPriyadarshan()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://en.wikipedia.org/wiki/Kalyani_Priyadarshan");
	}
}
