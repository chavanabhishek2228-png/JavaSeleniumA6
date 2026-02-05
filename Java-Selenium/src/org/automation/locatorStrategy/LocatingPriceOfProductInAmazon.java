package org.automation.locatorStrategy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatingPriceOfProductInAmazon {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		//driver.findElement(By.xpath("//button[@alt='Continue shopping']")).click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone 16");
		driver.findElement(By.id("nav-search-submit-button")).click();
		WebElement priceText = driver.findElement(By.xpath("//span[contains(text(),'iPhone 16 128 GB') "
				+ "and contains(text(),'Teal')]/../../../..//span[@class='a-price-whole']"));
		
		
		String price =priceText.getText();
		System.out.println("Price : "+price);
	}

}
