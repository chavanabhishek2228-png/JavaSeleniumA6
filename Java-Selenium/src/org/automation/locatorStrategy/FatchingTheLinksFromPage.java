package org.automation.locatorStrategy;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FatchingTheLinksFromPage {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		//driver.findElement(By.xpath("//button[@alt='Continue shopping']")).click();
		List<WebElement> links = driver.findElements(By.xpath("//a[@href]"));
	    System.out.println(links.size());	
    } 
}