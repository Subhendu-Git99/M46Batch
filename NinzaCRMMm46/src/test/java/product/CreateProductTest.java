package product;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import config.BaseClass;
import pom.CreateProductPage;
import pom.HomePage;

public class CreateProductTest extends BaseClass {
@Test
	public void CreateProductWithMandatoryFieldTest() throws IOException {
	
	FileInputStream fis= new FileInputStream("./src/test/resources/M46.xlsx");
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh=wb.getSheet("Sheet5");
	String ProductName=sh.getRow(1).getCell(0).getStringCellValue();
	String Price=sh.getRow(1).getCell(2).getStringCellValue();
	String Quantity=sh.getRow(1).getCell(1).getStringCellValue();
	String CATEGORY=sh.getRow(1).getCell(4).getStringCellValue();
	String VENDOR=sh.getRow(1).getCell(3).getStringCellValue();
	
	//Home Page
	HomePage hp= new HomePage(driver);
	hp.getProduct().click();
	//Create Product
	CreateProductPage cp= new CreateProductPage(driver);
	cp.getAddproduct().click();
	cp.getProductname().sendKeys(ProductName+jlib.randomAlphabet());
	
	WebElement quantity= cp.getQuantity(); 
	quantity.clear();
	quantity.sendKeys(Quantity);
	WebElement price=cp.getPrice();
	price.clear();
	price.sendKeys(Price);
	WebElement catagory=cp.getProductcategory();
	slib.selectByVisibleText(catagory, CATEGORY);
	WebElement Vendor=cp.getVendor();
	slib.selectByVisibleText(Vendor, VENDOR);
	cp.getAdd().click();
	WebElement toastMsg=hp.getToastmsg();
	slib.explicitWait(driver, toastMsg);
	String msg= toastMsg.getText();
//	if (msg.contains(ProductName)) {
//		System.out.println("Product Is Created");
//	}
//	else {
//		System.out.println("Product Is Not Created");
//	}
	}

}