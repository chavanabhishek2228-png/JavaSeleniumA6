package org.testPackage;

import org.genericLib.BaseTest;
import org.pomRepo.BasePage;
import org.pomRepo.CellPhonePage;
import org.pomRepo.ElectronicsPage;
import org.testng.annotations.Listeners;
import org.testng.asserts.SoftAssert;

@Listeners(org.genericLib.MyListener.class)
public class TC_AddToCart_001_Test extends BaseTest
{
	
	public void addTOCart() throws InterruptedException
	{
		BasePage bp = new BasePage(driver);
		bp.getElectronicsLink().click();
		
		ElectronicsPage ep = new ElectronicsPage(driver);
		ep.getCellPhone().click();
		
		Thread.sleep(2000);
		CellPhonePage cpp = new CellPhonePage(driver);
		cpp.getSmartphoneAddTOCartButton().click();
		
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(cpp.getproductAddedMsg().isDisplayed(), true, "Product is NOt Added to cart !");
		sa.assertAll();
	}
}
