package org.select.dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UsingSelectClassMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/reg");
		WebElement dateDropdown = driver.findElement(By.id("day"));
		Select select = new Select(dateDropdown);
		//Verifying date dropdown
		if(select.isMultiple())
		    System.out.println("Multi select Dropdown");
		else
			System.out.println("Single select Dropdown");
		//Fetching all option
		List<WebElement> allOptions = select.getOptions();
		//selecting all option
		for(int index=0; index<allOptions.size(); index++)
		{
			Thread.sleep(250);
			select.selectByIndex(index);
		}
	}
}
