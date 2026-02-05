package org.WebDriverMethods;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class NavigatingToUrl {
	public static void main(String[] args){
		  WebDriver driver=new ChromeDriver();
		  driver.get("https://www.zomato.com/pune");
	}
}
