package org.automation.webelemetsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToVerifyElementIsEnableOrNot {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		WebElement textBox1 = driver.findElement(By.id("textbox1"));
		System.out.println(textBox1.isEnabled()?"Textbox1 is Enabled":"Textbox1 is Disabled");
		
		WebElement textBox2 = driver.findElement(By.id("tb2"));
		System.out.println(textBox2.isEnabled()?"Textbox2 is Enabled":"Textbox2 is Disabled");
		
	}
}
