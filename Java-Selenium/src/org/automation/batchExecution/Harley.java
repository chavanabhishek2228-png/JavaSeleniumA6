package org.automation.batchExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Harley
{
	@Test
	public void launchingHarleyDevidson()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.harley-davidson.com/in/en/motorcycles/x-440-t.html");
		Reporter.log("Launched Harley Davidson");
	}
}
