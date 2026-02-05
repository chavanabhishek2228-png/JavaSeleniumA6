package org.automation.modularFramework;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage
{
	@FindBy(id = "gender-male") private WebElement maleRadioButton;
	@FindBy(id = "gender-female") private WebElement femaleRadioButton;
	@FindBy(id = "FirstName") private WebElement firstNameTB;
	@FindBy(id = "LastName") private WebElement lastNameTB;
	@FindBy(id = "Email") private WebElement emailTB;
	@FindBy(id = "Password") private WebElement passTB;
	@FindBy(id = "register-button") private WebElement registerButton;
	
	public RegisterPage(WebElement driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getFemaleRadioButton()
	{
		return femaleRadioButton;
	}
	
	public WebElement getFirstNameTB()
	{
		return firstNameTB;
	}
	
	public WebElement getlastNameTB()
	{
		return lastNameTB;
	}
	
	public WebElement getEmailTB()
	{
		return emailTB;
	}
	
	public WebElement getPassTB()
	{
		return passTB;
	}
	
	public WebElement getRegisterButton()
	{
		return registerButton;
	}
}
