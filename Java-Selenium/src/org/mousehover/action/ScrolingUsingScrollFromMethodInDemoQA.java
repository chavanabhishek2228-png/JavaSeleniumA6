package org.mousehover.action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;

public class ScrolingUsingScrollFromMethodInDemoQA
{
	public static void main(String[] args) throws InterruptedException
	{
	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://demoqa.com/droppable/");
	    WebElement draggable = driver.findElement(By.id("draggable"));
	    WebElement droppable = driver.findElement(By.id("droppable"));
	    Thread.sleep(1000);
	    Actions actions = new Actions(driver);
	    ScrollOrigin scrollOrigin = ScrollOrigin.fromElement(droppable);
	    actions.scrollFromOrigin(scrollOrigin, 0, 250).dragAndDrop(draggable, droppable).perform();
	}
}
