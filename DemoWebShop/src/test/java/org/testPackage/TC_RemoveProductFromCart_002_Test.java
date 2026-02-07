package org.testPackage;

import org.genericLib.BaseTest;
import org.pomRepo.BasePage;
import org.pomRepo.CellPhonePage;
import org.pomRepo.ElectronicsPage;
import org.pomRepo.ShoppingCartPage;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Listeners(org.genericLib.MyListener.class)
public class TC_RemoveProductFromCart_002_Test extends BaseTest
{
	@Test
	public void removeProductFromCartMethod() throws InterruptedException
	{
		BasePage bp = new BasePage(driver);
		bp.getElectronicsLink().click();
		
		ElectronicsPage ep = new ElectronicsPage(driver);
		ep.getCellPhone().click();
		
		CellPhonePage cpp = new CellPhonePage(driver);
		cpp.getSmartphoneAddTOCartButton().click();
		
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(cpp.getproductAddedMsg().isDisplayed(), true, "Product is NOt Added to cart !");
		
		bp.getShoppingCart().click();
		
		ShoppingCartPage scp = new ShoppingCartPage(driver);
		scp.removeSmartPhone();

		try 
		{
			if(scp.getSmartPhonelink().isDisplayed())
			{
				Reporter.log("Product is NOt Removed from cart !",true);
			}
		}
		catch(Exception e)
		{
			Reporter.log("Product is Removed from cart !",true);
		}
		finally
		{
			Reporter.log("The TestCase is Executed Successfully!!!",true);
		}
		
		sa.assertAll();
	}
}
