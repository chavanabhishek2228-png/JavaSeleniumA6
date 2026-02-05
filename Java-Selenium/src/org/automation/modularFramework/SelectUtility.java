package org.automation.modularFramework;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

/**
 * The class SelectUtility is mainly used to Handel the dropdown 
 * With this class we can create an object of select class 
 * and we can use it whnever we want
 * @author Abhi
 */
public class SelectUtility 
{
	/**
	 * This method accepts WebElement type of Refrence and visiblText
	 *  
	 * @param element[WebElement]
	 * @param visibleText[String]
	 */
	public void selectByVisibleText(WebElement element,String visibleText) 
	{
		Select sel = new Select(element);
		sel.selectByVisibleText(visibleText);
	}
}
