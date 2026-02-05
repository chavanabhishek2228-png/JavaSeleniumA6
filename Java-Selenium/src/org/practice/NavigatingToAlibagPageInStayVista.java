package org.practice;

import java.time.Duration;

import org.automation.modularFramework.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class NavigatingToAlibagPageInStayVista
{
	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebDriverWait explicitwait = new WebDriverWait(driver, Duration.ofSeconds(30));
		driver.get("https://www.stayvista.com/");
		 
		driver.findElement(By.xpath("//span[text()='Best Rated Villas']/../..//span[text()='Alibaug']")).click();
		driver.findElement(By.xpath("//p[text()='Gardenéa']/../../..//img[@alt='arrow']")).click();
	}
}
