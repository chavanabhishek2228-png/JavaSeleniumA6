package org.automation.actionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformingRightClickAction 
{
	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ilovepdf.com/");
		WebElement compressLink = driver.findElement(By.linkText("COMPRESS PDF"));
		
		 //button.click();  //Using Web Element method
		Actions actions = new Actions(driver);
		actions.contextClick(compressLink).perform();
		//actions.moveToElement(compressLink).contextClick().perform();
		
	}
}
