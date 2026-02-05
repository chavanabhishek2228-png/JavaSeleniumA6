package org.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathOnInstagram {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com");
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("chavan_abhi_03");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("ABHI121315");
		driver.findElement(By.xpath("//div[text()='Log in']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[text()='Reels']")).click();
	}
}
