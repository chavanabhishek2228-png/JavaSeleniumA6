package org.automation.webelemetsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FatchingTheTextInAmazon
{
     public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
	//	driver.findElement(By.id("nav-search-submit-button")).click();
		String productName = driver.findElement(By.xpath("//span[contains(text(),'Dragon') and contains(text(),'Pack of 1)')]")).getText();
	    System.out.println(productName);
     }
}
