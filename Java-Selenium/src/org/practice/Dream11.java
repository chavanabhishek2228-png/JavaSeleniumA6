package org.practice;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dream11
{
	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.dream11.com/fantasy-sports");
		//1.Using frame(String NameorId)
		//driver.switchTo().frame("send-sms-iframe");
		
		//2.Using frame(int index);
		//driver.switchTo().frame(0);
		
		//3.Using frame(Webelement frameElement
		WebElement frameElement = driver.findElement(By.id("send-sms-iframe"));
		driver.switchTo().frame(frameElement);
		
		driver.findElement(By.id("regEmail")).sendKeys("7620881245");
		driver.findElement(By.id("regUser")).click();
	}
}
