package org.automation.modularFramework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyAccountPage 
{
	@FindBy(linkText = "Addresses") private WebElement addresslink;
//	@FindBy(linkText = "Addresses") private WebElement addresslink;
//	@FindBy(linkText = "Addresses") private WebElement addresslink;
	
	public MyAccountPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
}
