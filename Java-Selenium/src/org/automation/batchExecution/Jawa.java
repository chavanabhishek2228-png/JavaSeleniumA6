package org.automation.batchExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

;

public class Jawa 
{
	@Test
	public void launching42Bobber()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.jawayezdimotorcycles.com/products/jawa-42-bobber");
		Reporter.log("Launched 42 Bobber");
	}
	
	@Test
	public void launchingPerak()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.jawayezdimotorcycles.com/products/jawa-perak");
		Reporter.log("Launched Perak");
	}
}
