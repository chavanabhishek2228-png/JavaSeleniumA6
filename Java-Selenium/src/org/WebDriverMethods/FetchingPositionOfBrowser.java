package org.WebDriverMethods;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingPositionOfBrowser {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.suzukimotorcycle.co.in/");
		driver.manage().window().maximize();
		Point position=driver.manage().window().getPosition();
		System.out.println(position);
		System.out.println("X : "+position.getX());
		System.out.println("Y : "+position.getY());
		
		//New Position
		Point targetPosition = new Point(-200,-50);
		driver.manage().window().setPosition(targetPosition);
	}
}
