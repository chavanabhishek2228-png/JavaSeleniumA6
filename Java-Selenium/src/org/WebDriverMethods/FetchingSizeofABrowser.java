package org.WebDriverMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingSizeofABrowser {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.suzukimotorcycle.co.in/");
		Dimension size=driver.manage().window().getSize();
		System.out.println(size);
		System.out.println("Height : "+size.height);
		System.out.println("Width : "+size.width);
		
		//Fething the size of browser which is Maximize
		driver.manage().window().maximize();
		Dimension maxsize=driver.manage().window().getSize();
		System.out.println(maxsize);
		System.out.println("Height : "+maxsize.height);
		System.out.println("Width : "+maxsize.width);
	}
	
}
