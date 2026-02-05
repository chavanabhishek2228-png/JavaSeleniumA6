package org.automation.webelemetsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidatingTheEmailEnteredInFBlogin {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		String email= "chavanabhi@gmail.com";
		WebElement emailTextBox = driver.switchTo().activeElement();
		
		emailTextBox.sendKeys("email");
		String enteredemail = emailTextBox.getAttribute("value");
		
		if(emailTextBox.equals(enteredemail))
		{
			System.out.println("Email successfully Entered");
		}
		else
		{
			System.out.println("Invalid Email");
		}
	}
}
