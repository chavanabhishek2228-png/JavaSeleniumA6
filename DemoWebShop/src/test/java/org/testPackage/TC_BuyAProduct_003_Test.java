package org.testPackage;

import java.security.PublicKey;

import org.genericLib.BaseTest;
import org.genericLib.Flib;
import org.pomRepo.BasePage;
import org.pomRepo.CellPhonePage;
import org.pomRepo.CheckoutPage;
import org.pomRepo.ElectronicsPage;
import org.pomRepo.ShoppingCartPage;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Listeners(org.genericLib.MyListener.class)
public class TC_BuyAProduct_003_Test extends BaseTest 
{
	@Test
	public void buyProductMethod()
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
		scp.getSmartPhoneItem().click();
		scp.getTermsOfServiceCheckBox().click();
		scp.getCheckoutButton().click();
		
		String sheetName = "BuyingProduct";
		
		String city = Flib.getWorkbookCellValue(EXCEL_PATH_TEST,sheetName, 1, 1);
		String address = Flib.getWorkbookCellValue(EXCEL_PATH_TEST,sheetName, 1, 0);
		String zip = Flib.getWorkbookCellValue(EXCEL_PATH_TEST,sheetName, 1, 2);
		String contact = Flib.getWorkbookCellValue(EXCEL_PATH_TEST,sheetName, 1, 3);
		
		int rn = Flib.generateRandomNo();
		String phoneNo = contact+rn;
		
		CheckoutPage cop = new CheckoutPage(driver);
		cop.buyingSmartPhone(city,address,zip,phoneNo);
		sa.assertAll();
	}
}
