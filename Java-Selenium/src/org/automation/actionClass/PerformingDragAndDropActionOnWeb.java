package org.automation.actionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformingDragAndDropActionOnWeb
{
	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/HP/Downloads/DragDrop.html");
		WebElement Oslo = driver.findElement(By.id("box1"));
		WebElement Stockholm = driver.findElement(By.id("box2"));
		WebElement Washington = driver.findElement(By.id("box3"));
		WebElement Copenhagen = driver.findElement(By.id("box4"));
		WebElement Seoul = driver.findElement(By.id("box5"));
		WebElement Rome = driver.findElement(By.id("box6"));
		WebElement Madrid = driver.findElement(By.id("box7"));
		
		WebElement Italy = driver.findElement(By.id("box106"));
		WebElement Spain = driver.findElement(By.id("box107"));
		WebElement Norway = driver.findElement(By.id("box101"));
		WebElement Denmark = driver.findElement(By.id("box104"));
		WebElement South_Korea = driver.findElement(By.id("box105"));
		WebElement Sweden = driver.findElement(By.id("box102"));
		WebElement United_States = driver.findElement(By.id("box103"));
		
		Actions actions = new Actions(driver);
		actions.dragAndDrop(Stockholm,Sweden).perform();
		actions.dragAndDrop(Rome,Italy).perform();
		actions.dragAndDrop(Seoul,South_Korea).perform();
		actions.dragAndDrop(Copenhagen,Denmark).perform();
		actions.dragAndDrop(Madrid,Spain).perform();
		actions.dragAndDrop(Oslo,United_States).perform();
		actions.dragAndDrop(Washington,Norway).perform();
		
	}
}
