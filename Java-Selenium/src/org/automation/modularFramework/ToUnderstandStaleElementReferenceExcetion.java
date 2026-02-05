package org.automation.modularFramework;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUnderstandStaleElementReferenceExcetion {
 public static void main(String[] args) throws InterruptedException
 {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(500);
		
		WebElement loginLink = driver.findElement(By.linkText("Log in"));
		loginLink.click();
		Thread.sleep(500);

		
	    WebElement emailTB = driver.findElement(By.id("Email"));
        emailTB.sendKeys(" vishalk11@gmail.com");

	    WebElement passwordTB = driver.findElement(By.id("Password"));
	    driver.navigate().refresh();;
	    
	    //StaleElementReferenceException is occured when element change threre address after a refresh 
	    passwordTB.sendKeys("vhk123");
		Thread.sleep(500);

	    
		WebElement loginButton = driver.findElement(By.xpath("//input[@value='Log in']"));
		loginButton.click();


}
}
