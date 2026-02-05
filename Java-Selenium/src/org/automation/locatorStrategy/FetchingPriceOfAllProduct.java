package org.automation.locatorStrategy;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingPriceOfAllProduct {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		//driver.findElement(By.xpath("//button[@alt='Continue shopping']")).click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone 16");
		driver.findElement(By.id("nav-search-submit-button")).click();
		 List<WebElement> priceText = driver.findElements(By.className("a-whole-price"));
		
		for( WebElement priceText1 :priceText)
		System.out.println(priceText1.getText());
	}

}


