package org.automation.actionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformingMouseHoverEventsInDWS {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement electronicsDropDown = driver.findElement(By.partialLinkText("ELECTRONICS"));
		
		Actions actions = new Actions(driver);
		actions.moveToElement(electronicsDropDown).perform();
		Thread.sleep(500);
		actions.moveToLocation(450, 200).perform();
		actions.moveByOffset(450-450,290-200).click().perform();
		
	}
} 
