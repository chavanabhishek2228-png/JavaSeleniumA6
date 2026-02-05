package org.select.dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UsingMultiSelectMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		WebElement multiSelectDropdown = driver.findElement(By.id("multiselect1"));
		Select select = new Select(multiSelectDropdown);
		List<WebElement> allOption = select.getOptions();
		
		for(WebElement option:allOption)
		{
			String text = option.getText();
			select.selectByVisibleText(text);		
		}
		Thread.sleep(1000);
		//deslecting by index
		select.deselectByIndex(1);
		
		Thread.sleep(1000);
		//deslecting by value
		select.deselectByValue("audix");
		
		Thread.sleep(1000);
		select.selectByIndex(1);
		
		Thread.sleep(1000);
		//deslecting by Visible text
		select.deselectByVisibleText("Volvo");
		
		Thread.sleep(1000);
		//deslecting All 
		select.deselectAll();
	}
}
