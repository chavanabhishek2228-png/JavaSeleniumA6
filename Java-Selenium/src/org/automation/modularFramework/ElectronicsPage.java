package org.automation.modularFramework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ElectronicsPage
{
	@FindBy(partialLinkText = "Cell phones") private WebElement cellPhone;
	@FindBy(partialLinkText = "Camera, photo") private WebElement cameraPhotos;
	
	public ElectronicsPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getCellPhone()
	{
		return cellPhone;
	}
	
	public WebElement getCameraPhotos()
	{
		return cameraPhotos;
	}
}
