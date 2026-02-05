package org.automation.locatorStrategy;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatingElementsUsingIDInFB {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement emailTextBox = driver.findElement(By.id("email"));
		emailTextBox.sendKeys("abhi");
		Thread.sleep(2000);
		emailTextBox.sendKeys("@gmail.com");
		WebElement passTextBox =driver.findElement(By.id("pass"));
		passTextBox.sendKeys("abhi@123");
		driver.findElement(By.name("login")).click();
	}
}
