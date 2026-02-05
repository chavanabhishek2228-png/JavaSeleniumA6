package org.automation.webelemetsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingTheTextPresentInTag {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		String text = driver.findElement(By.cssSelector("h2")).getText();
		System.out.println(text);
	}
}
