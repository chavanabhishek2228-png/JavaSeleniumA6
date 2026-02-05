package org.automation.assertions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UnderstandingHardAssert {

	
	@Test
	public void validLogin() throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		
		String expectedtitle="Demo Web Shop";
		String expectedLoginPageTitle="Demo Web Shop. Login";
		
		Assert.assertEquals(driver.getTitle(), expectedtitle, "Welcome page is not visible");
		//if title is not correect as expected title than this assert work
		
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(500);
		
		Assert.assertEquals(driver.getTitle(), expectedLoginPageTitle, "login page is not displayed");
		
		driver.findElement(By.id("Email")).sendKeys("vk123@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("vk@123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		driver.quit();		
	}
	
}