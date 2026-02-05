package org.automation.locatorStrategy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegistrationInDWS {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/register");
		driver.findElement(By.id("gender-male")).click();
		driver.findElement(By.id("FirstName")).sendKeys("Hritik");
		driver.findElement(By.id("LastName")).sendKeys("Roshan");
		driver.findElement(By.id("Email")).sendKeys("hritik@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("hritik123");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("hritik123");
		driver.findElement(By.name("register-button")).click();
	}
}
