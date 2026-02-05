package org.automation.webelemetsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingTheColorOfErrorMsg {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("abc",Keys.TAB);
		WebElement textColor = driver.findElement(By.xpath("//span[contains(text(),'Pl')]"));
		
		System.out.println("Error Massage text color : "+textColor.getCssValue("color"));
		
	}
}
