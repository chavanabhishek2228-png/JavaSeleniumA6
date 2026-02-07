package org.genericLib;

import java.time.Duration;

import org.genericLib.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.pomRepo.BasePage;
import org.pomRepo.LoginPage;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseTest implements FrameWorkConstants
{

	public static WebDriver driver;	
	@BeforeClass
	public void browserSetUp()
	{		
		String browser = Flib.getPropertyValue(PROPERTIES_PATH_MAIN, "chrome");
		String url = Flib.getPropertyValue(PROPERTIES_PATH_MAIN,"url");
		
		if(browser.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
		}
		else
		{
			driver = new EdgeDriver();
		}
				
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
	}
	
	@BeforeMethod
	public void login() 
	{
		String sheetName = "Register";
		String email = Flib.getWorkbookCellValue(EXCEL_PATH_MAIN,sheetName, 1, 3);
		String pass =  Flib.getWorkbookCellValue(EXCEL_PATH_MAIN,sheetName, 1, 4);
		
		BasePage bp = new BasePage(driver);
		bp.getLoginLink().click();
		
		LoginPage lp = new LoginPage(driver);
		lp.getEmailTB().sendKeys(email);
		lp.getPassTB().sendKeys(pass);
		lp.getLoginButton().click();
		
//		driver.findElement(By.linkText("Log in")).click();
//		driver.findElement(By.id("Email")).sendKeys(email);
//		driver.findElement(By.id("Password")).sendKeys(pass);
//		driver.findElement(By.xpath("//input[@value = 'Log in']")).click();
		
	}
	
	@AfterMethod
	public void logout()
	{
		BasePage bp = new BasePage(driver);
		bp.getLogoutLink().click();
		
		//driver.findElement(By.linkText("Log out")).click();
	}
	
	@AfterClass
	public void browserTearDown()
	{
		driver.quit();
	}
}
