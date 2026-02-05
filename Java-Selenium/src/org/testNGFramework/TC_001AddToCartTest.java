package org.testNGFramework;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

//@Listeners(org.testNGFramework.MyListener.class)
public class TC_001AddToCartTest extends BaseTest
{
	@Test
	public void addTocart()
	{
		driver.findElement(By.partialLinkText("ELECTRONICS")).click();
		driver.findElement(By.partialLinkText("Cell phones")).click();
		driver.findElement(By.xpath("//a[text(='Smartphone']/../../..//input")).click();
//		WebElement cartButton = driver.findElement(By.partialLinkText("Shopping cart"));
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
//		wait.until(ExpectedConditions.elementToBeClickable(cartButton));
//		cartButton.click();
		WebElement confirmmsg = driver.findElement(By.xpath("//p[text()='The product has been added to your ']"));
		if(confirmmsg.isDisplayed())
		{
			Reporter.log("Product is added to the Cart.",true);
		}
		else
		{
			Reporter.log("Product is Not added to the Cart.",true);
		}
	}
}
