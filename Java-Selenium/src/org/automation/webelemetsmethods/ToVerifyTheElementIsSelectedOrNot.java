package org.automation.webelemetsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToVerifyTheElementIsSelectedOrNot {


	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		WebElement penTextBox = driver.findElement(By.xpath("//input[@value='Pen' and @name]"));
		WebElement bookTextBox = driver.findElement(By.xpath("//input[@value='Book']"));
		
		System.out.println(penTextBox.isSelected() ? "This is Selected by Default":"This is Not Selected by Default");
		
		System.out.println(bookTextBox.isSelected() ? "This is Selected by Default":"This is Not Selected by Default");
	}
}
