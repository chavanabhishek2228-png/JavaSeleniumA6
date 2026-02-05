package org.automation.modularFramework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CellPhonePage 
{
	@FindBy(xpath = "//a[text()='Smartphone']/../../..//input") private WebElement smartphoneAddTOCartButton;
	@FindBy(xpath = "//p[text()='The product has been added to your ']")private WebElement productAddedMsg;
	
	public CellPhonePage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getSmartphoneAddTOCartButton()
	{
		return smartphoneAddTOCartButton;
	}
	
	public WebElement getproductAddedMsg()
	{
		return productAddedMsg;
	}
}
