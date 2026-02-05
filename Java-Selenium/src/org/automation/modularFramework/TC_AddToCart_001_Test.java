package org.automation.modularFramework;

import org.testng.asserts.SoftAssert;

public class TC_AddToCart_001_Test extends BaseTest
{
	
	public void addTOCart()
	{
		BasePage bp = new BasePage(driver);
		bp.getElectronicsLink().click();
		
		ElectronicsPage ep = new ElectronicsPage(driver);
		ep.getCellPhone().click();
		
		CellPhonePage cpp = new CellPhonePage(driver);
		cpp.getSmartphoneAddTOCartButton().click();
		
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(cpp.getproductAddedMsg().isDisplayed(), true, "Product is NOt Added to cart !");
		sa.assertAll();
	}
}
