package org.capturingScreenShots;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class CaptureingScreenshotsOfwebElement {

	public static void main(String[] args) throws IOException 
	{
		LocalDateTime ldt = LocalDateTime.now();
		String timestamp = ldt.toString().replace(":", "-");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//button[@alt='Continue shopping']")).click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone 16");
		driver.findElement(By.id("nav-search-submit-button")).click();
		WebElement product = driver.findElement(By.xpath
				("//span[text()='iPhone 16 128 GB: 5G Mobile Phone with Camera Control, A18 Chip and a Big Boost in Battery Life. Works with AirPods; White']/../../../.."));
		
		
		//step 1:
		File src = product.getScreenshotAs(OutputType.FILE);
		//Step 2:		
				File dest = new File("./Errorshots/screenshot"+timestamp+".png");
				FileHandler.copy(src, dest);
	}
}
