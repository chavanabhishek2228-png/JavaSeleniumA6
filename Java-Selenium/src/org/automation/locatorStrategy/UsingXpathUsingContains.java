package org.automation.locatorStrategy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathUsingContains {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		driver.findElement(By.xpath("//button[@alt='Continue shopping']")).click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Shoes for men");
		driver.findElement(By.xpath("//span[@id='nav-search-submit-text']")).click();
		driver.findElement(By.xpath("//span[contains(text(),'THUNDER-07')]")).click();
		
	}
}
