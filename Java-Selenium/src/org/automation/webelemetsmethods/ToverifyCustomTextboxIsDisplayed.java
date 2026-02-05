package org.automation.webelemetsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToverifyCustomTextboxIsDisplayed {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/reg");
		WebElement customGenderBox = driver.findElement(By.id("custom_gender"));
		if(!customGenderBox.isDisplayed())
		{
			driver.findElement(By.xpath("//label[text()='Custom']")).click();
		}
		customGenderBox.sendKeys("LGBTQ+"); 
		
	}
}
