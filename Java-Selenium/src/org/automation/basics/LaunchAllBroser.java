package org.automation.basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.Scanner;

public class LaunchAllBroser {
	public static void main(String[] args){
		  WebDriver driver;
		Scanner s=new Scanner(System.in);
		System.out.print("Enter The Browser which is you want to Automate : ");
		String browsername=s.next();
        
		if(browsername.equalsIgnoreCase("Chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(browsername.equalsIgnoreCase("FireFox"))
		{
			driver=new FirefoxDriver();
		}
		else if(browsername.equalsIgnoreCase("microsoftedge"))
		{
			driver=new EdgeDriver();
		}
		else
		{
			System.err.println("Invalid Browser Name");
		}
	}

}
