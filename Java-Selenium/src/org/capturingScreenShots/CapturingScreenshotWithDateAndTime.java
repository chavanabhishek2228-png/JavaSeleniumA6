package org.capturingScreenShots;


import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class CapturingScreenshotWithDateAndTime {

	public static void main(String[] args) throws InterruptedException, IOException 
	{
		LocalDateTime ldt = LocalDateTime.now();
		String timestamp = ldt.toString().replace(":", "-");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.yamaha-motor-india.com/");
		Thread.sleep(2000);
		//Step 1 : 
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		//Step 2 :
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		//Step 3 :		
		File dest = new File("./Errorshots/screenshot"+timestamp+".png");
		FileHandler.copy(src, dest);
		
	
	}
}
