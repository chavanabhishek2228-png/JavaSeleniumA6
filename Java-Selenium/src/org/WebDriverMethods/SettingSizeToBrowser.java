package org.WebDriverMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SettingSizeToBrowser {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.suzukimotorcycle.co.in/");
		Dimension targetSize=new Dimension(650,650);
		driver.manage().window().setSize(targetSize);
	}
}
