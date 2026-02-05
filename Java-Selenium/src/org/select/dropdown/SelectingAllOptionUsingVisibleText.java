package org.select.dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectingAllOptionUsingVisibleText {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/reg");
		WebElement monthDropdown = driver.findElement(By.id("month"));
		Select select = new Select(monthDropdown);
		List<WebElement> allOption = select.getOptions();
		
		for(WebElement option:allOption)
		{
			String text = option.getText();
			select.deselectByVisibleText(text);		
		}
	}
}
