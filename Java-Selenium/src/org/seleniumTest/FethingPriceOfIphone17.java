package org.seleniumTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FethingPriceOfIphone17
{
	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Iphone 17");
		driver.findElement(By.id("nav-search-submit-button")).click();
		driver.findElement(By.xpath("//span[contains(text(),'iPhone 17 Pro Max 256 GB') and contains(text(),'Silver')]/../../../../..//button")).click();
		WebElement price = driver.findElement(By.xpath("//span[contains(text(),'iPhone 17 Pro Max 256 GB') and contains(text(),'Silver')]/../../../../..//span[text()='₹']/.."));
		System.out.println(price.getText());
	}
}
