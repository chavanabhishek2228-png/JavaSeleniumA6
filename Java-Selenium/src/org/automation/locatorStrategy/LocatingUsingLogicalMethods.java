package org.automation.locatorStrategy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatingUsingLogicalMethods {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/HP/Downloads/XpathLogicalAnd.html");
		WebElement firstname = driver.findElement(By.xpath("//input[@id='f-name' or @name='first']"));
		firstname.clear();
		firstname.sendKeys("Abhishek");
		
		WebElement lastname = driver.findElement(By.xpath("//input[@id='l-name' or @name='last']"));
		lastname.clear();
		lastname.sendKeys("Chavan");
		
		driver.findElement(By.xpath("//input[@name='gender' and @value='M']")).click();
	}

}
