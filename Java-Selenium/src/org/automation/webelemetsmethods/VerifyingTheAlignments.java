package org.automation.webelemetsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyingTheAlignments {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		WebElement emailTextBox = driver.findElement(By.id("email"));
		WebElement passwordTextBox = driver.findElement(By.id("passContainer"));
		
		//fetching the size and location of both element
		Dimension emailTBSize = emailTextBox.getSize();
		Dimension PassTBSize = passwordTextBox.getSize();
		
		Point emailTBLoc = emailTextBox.getLocation();
		Point PassTBLoc = passwordTextBox.getLocation();
		
		//verifying left Alignment
		if(emailTBLoc.getX()==PassTBLoc.getX())
		{
			System.out.println("The Left alignment is Proper");
		}
		else
		{
			System.out.println("The left alignment is inproper");
		}
		
		//verifying Right Alignment
		if(emailTBLoc.getX()+emailTBSize.getWidth()==PassTBLoc.getX()+PassTBSize.getWidth())
		{
			System.out.println("The Right alignment is Proper");
		}
		else
     	{
			System.out.println("The Right alignment is inproper");
		}
		
		//verifying overlapping
		if(PassTBLoc.getY()-(emailTBLoc.getY()+emailTBSize.getHeight())>0) 
		{
			System.out.println("Elements are not overlaped");
		}
		else
		{
			System.out.println("Elements are overlaped");
		}
	}
}















