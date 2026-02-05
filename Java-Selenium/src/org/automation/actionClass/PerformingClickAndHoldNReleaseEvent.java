package org.automation.actionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformingClickAndHoldNReleaseEvent
{
	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/HP/Downloads/DragDrop.html");
		
		Actions actions = new Actions(driver);
		WebElement Capitals = driver.findElement(By.xpath("//div[text()='Washington']"));
		WebElement Country = driver.findElement(By.id("//div[text()='United States']"));
		actions.clickAndHold(Capitals).clickAndHold();
		
	}
}
