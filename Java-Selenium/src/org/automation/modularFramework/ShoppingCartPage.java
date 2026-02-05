package org.automation.modularFramework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPage
{
	@FindBy(xpath = "(//a[text()='Smartphone'])[2]/../..//input[@type='checkbox']") private WebElement smartPhoneItem;
	@FindBy(name = "updatecart") private WebElement updateCartButton;
	@FindBy(name = "continueshopping") private WebElement continueshoppingButton;
	@FindBy(id = "termsofservice") private WebElement termsOfServiceCheckBox;
	@FindBy(id = "checkout") private WebElement checkoutButton;
	@FindBy(xpath = "(//a[text()='Smartphone'])[2]") private WebElement smartPhonelink;
	
	public ShoppingCartPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getSmartPhoneItem()
	{
		return smartPhoneItem;
	}
	
	public WebElement getSmartPhonelink()
	{
		return smartPhonelink;
	}
	
	public WebElement getUpdateCartButton()
	{
		return updateCartButton;
	}
	
	public WebElement getContinueshoppingButton()
	{
		return continueshoppingButton;
	}
	
	public WebElement getTermsOfServiceCheckBox()
	{
		return termsOfServiceCheckBox;
	}
	
	public WebElement getCheckoutButton()
	{
		return checkoutButton;
	}
	
	public void removeSmartPhone() throws InterruptedException
	{
		smartPhoneItem.click();
		Thread.sleep(1000);
		updateCartButton.click();
	}
}
