package org.automation.modularFramework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage
{
	@FindBy(id = "Email") private WebElement emailTB;
	@FindBy(id = "Password") private WebElement passTB;
	@FindBy(id = "RememberMe") private WebElement rememberMeCheckbox;
	@FindBy(linkText = "Forgot password?") private WebElement forgotpassLink;
	@FindBy(xpath = "//input[@value='Log in']") private WebElement loginButton;
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getEmailTB()
	{
		return emailTB;
	}
	
	public WebElement getPassTB()
	{
		return passTB;
	}
	
	public WebElement getForgotpassLink()
	{
		return forgotpassLink;
	}
	
	public WebElement RememberMeCheckbox()
	{
		return rememberMeCheckbox;
	}
	
	public WebElement getLoginButton()
	{
		return loginButton;
	}

}
