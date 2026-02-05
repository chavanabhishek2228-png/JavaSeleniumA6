package org.select.dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UsingGetSelectedOptionMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		WebElement multiSelectDropdown = driver.findElement(By.id("multiselect1"));
		Select select = new Select(multiSelectDropdown);
		List<WebElement> allOption = select.getOptions();
		select.selectByIndex(1);
		select.selectByIndex(2);
		System.out.println("========= All Selected Option ==========");
		for(WebElement option:allOption)
		{
			System.out.println(option.getText());			
		}
		
	
		List<WebElement> selectedOption = select.getAllSelectedOptions();
		
		System.out.println("========= All Selected Option ==========");
		for(WebElement option:selectedOption)
		{
			System.out.println(option.getText());			
		}
		
		allOption.removeAll(selectedOption);
		System.out.println("========= All Unselected Option ==========");
		for(WebElement option:allOption)
		{
			System.out.println(option.getText());			
		}
		
	}
}
