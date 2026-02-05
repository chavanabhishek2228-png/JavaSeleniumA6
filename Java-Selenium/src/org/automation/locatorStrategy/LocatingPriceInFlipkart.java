package org.automation.locatorStrategy;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatingPriceInFlipkart {

	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("Best smart phone under 5000",Keys.ENTER);
		WebElement priceelment = driver.findElement(By.xpath("(//div[contains(text(),'itel Aura') and "
				+ "contains(text(),'Glorious Orange')]/../..//div[contains(text(),'₹')])[1]mm"));
	    String price=priceelment.getText();
	    System.out.println("Price : "+price);
	}
}
