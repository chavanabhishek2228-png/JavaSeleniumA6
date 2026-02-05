package org.automation.locatorStrategy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatingButtonUsingCssSelector
{

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/registe");
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("hritik@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("hritik123");
		driver.findElement(By.cssSelector("input[value=\'Log in\']")).click();
	}
}
