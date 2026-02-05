package org.WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchingControlToANewTabOrWindow {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://cococart.in/");
		//to open a new Tab
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://lepure.in/");
		//to open new window
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://manamchocolate.com/");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.ferrerorocher.com/in/en/");
	}
}
