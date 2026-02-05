package org.automation.batchExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;


public class Suzuki
{
	@Test
	public void launchingHyabuza()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://suzukicycles.com/sportbike/2025/hayabusa");
		Reporter.log("Launched Hyabuza");
	}
}
