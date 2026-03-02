package implementation2;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.SeleniumUtility;
import pom.CreateProductPage;
import pom.HomePage;
import pom.LoginPage;

public class CreateProductWithMandatoryField {
	public static void main(String[] args) throws IOException  {
		PropertyUtility plib=new PropertyUtility();
		ExcelUtility elib=new ExcelUtility();
		JavaUtility jlib= new JavaUtility();
		SeleniumUtility slib= new SeleniumUtility();
		String BROWSER = plib.toReadDataFromPropertyFile("browser");
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME = plib.toReadDataFromPropertyFile("username");
		String PASSWORD= plib.toReadDataFromPropertyFile("password");	
		FileInputStream fis= new FileInputStream("./src/test/resources/M46.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet5");
		String ProductName=sh.getRow(1).getCell(0).getStringCellValue();
		String Price=sh.getRow(1).getCell(2).getStringCellValue();
		String Quantity=sh.getRow(1).getCell(1).getStringCellValue();
		String CATEGORY=sh.getRow(1).getCell(4).getStringCellValue();
		String VENDOR=sh.getRow(1).getCell(3).getStringCellValue();
		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			ChromeOptions setting=new ChromeOptions();
			Map<String, Object> prefs= new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false);
			setting.setExperimentalOption("prefs", prefs);
			driver=new ChromeDriver(setting);
		}
		else if (BROWSER.equals("edge")) {
			driver= new EdgeDriver();
		}
		else if (BROWSER.equals("firefox")) {
			driver= new FirefoxDriver();
		}
		slib.maximize(driver);
		slib.implicitWait(driver);
		driver.get(URL);
		
		//Login Page
		LoginPage lp= new LoginPage(driver);
		lp.getUn().sendKeys(USERNAME);
		lp.getPwd().sendKeys(PASSWORD);
		lp.getLoginbutton().click();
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
		if (msg.contains(ProductName)) {
			System.out.println("Product Is Created");
		}
		else {
			System.out.println("Product Is Not Created");
		}
		WebElement profile=hp.getProfile();
		slib.clickOnElement(driver, profile);
		hp.getLogout().click();
		driver.quit();
	}
}


























































































//package implementation2;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.util.HashMap;
//import java.util.Map;
//
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.ss.usermodel.WorkbookFactory;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//
//import genericUtility.ExcelUtility;
//import genericUtility.JavaUtility;
//import genericUtility.PropertyUtility;
//import genericUtility.SeleniumUtility;
//
//public class CreateProductWithMandatoryField {
//	public static void main(String[] args) throws IOException, InterruptedException  {
//		PropertyUtility plib=new PropertyUtility();
//		ExcelUtility elib=new ExcelUtility();
//		JavaUtility jlib= new JavaUtility();
//		SeleniumUtility slib= new SeleniumUtility();
//		String BROWSER = plib.toReadDataFromPropertyFile("browser");
//		String URL = plib.toReadDataFromPropertyFile("url");
//		String USERNAME = plib.toReadDataFromPropertyFile("username");
//		String PASSWORD= plib.toReadDataFromPropertyFile("password");	
//		FileInputStream fis= new FileInputStream("./src/test/resources/M46.xlsx");
//		Workbook wb=WorkbookFactory.create(fis);
//		Sheet sh=wb.getSheet("Sheet5");
//		String ProductName=sh.getRow(1).getCell(0).getStringCellValue();
//		String Price=sh.getRow(1).getCell(2).getStringCellValue();
//		String Quantity=sh.getRow(1).getCell(1).getStringCellValue();
//		String VENDOR=sh.getRow(1).getCell(3).getStringCellValue();
//		String CATEGORY=sh.getRow(1).getCell(4).getStringCellValue();
//		WebDriver driver = null;
//		if (BROWSER.equals("chrome")) {
//			ChromeOptions setting=new ChromeOptions();
//			Map<String, Object> prefs= new HashMap<>();
//			prefs.put("profile.password_manager_leak_detection", false);
//			setting.setExperimentalOption("prefs", prefs);
//			driver=new ChromeDriver(setting);
//		}
//		else if (BROWSER.equals("edge")) {
//			driver= new EdgeDriver();
//		}
//		else if (BROWSER.equals("firefox")) {
//			driver= new FirefoxDriver();
//		}
//		slib.maximize(driver);
//		slib.implicitWait(driver);
//		driver.get(URL);
//		driver.findElement(By.id("username")).sendKeys(USERNAME);
//		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
//		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
//		driver.findElement(By.xpath("//a[normalize-space()='Products']")).click();
//		driver.findElement(By.xpath("//span[normalize-space()='Add Product']")).click();
//		driver.findElement(By.xpath("//input[@name='productName']")).sendKeys(ProductName+jlib.randomAlphabet());
//		WebElement quantity= driver.findElement(By.xpath("//input[@name='quantity']"));
//		quantity.clear();
//		quantity.sendKeys(Quantity);
//		WebElement price= driver.findElement(By.xpath("//input[@name='price']"));
//		price.clear();
//		price.sendKeys(Price);
//		WebElement catagory=driver.findElement(By.xpath("//select[@name='productCategory']"));
//		slib.selectByVisibleText(catagory, CATEGORY);
//		WebElement Vendor=driver.findElement(By.xpath("//select[@name='vendorId']"));
//		Thread.sleep(3000);
//		slib.selectByVisibleText(Vendor,VENDOR);
//		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
//		WebElement toastMsg=driver.findElement(By.xpath("//div[@role='alert']"));
//		slib.explicitWait(driver, toastMsg);
//		String msg= toastMsg.getText();
//		
//		if (msg.contains(ProductName)) {
//			System.out.println("Product  Created");
//		}
//		else {
//			System.out.println("Product  Not Created");
//		}
//		
//		WebElement profile=driver.findElement(By.xpath("//div[@class='user-icon']"));
//		slib.clickOnElement(driver, profile);
//		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
//		driver.quit();
//		
//	}
//}















































































































































//package implementation2;
//
//import java.io.FileInputStream;
//import java.io.FileNotFoundException;
//import java.io.IOException;
//import java.time.Duration;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Properties;
//import java.util.Random;
//
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.ss.usermodel.WorkbookFactory;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import genericUtility.ExcelUtility;
//import genericUtility.JavaUtility;
//import genericUtility.PropertyUtility;
//import genericUtility.SeleniumUtility;
//
//public class CreateProductWithMandatoryField {
//	public static void main(String[] args) throws IOException  {
//		PropertyUtility plib=new PropertyUtility();
//		ExcelUtility elib=new ExcelUtility();
//		JavaUtility jlib= new JavaUtility();
//		SeleniumUtility slib= new SeleniumUtility();
//		String BROWSER = plib.toReadDataFromPropertyFile("browser");
//		String URL = plib.toReadDataFromPropertyFile("url");
//		String USERNAME = plib.toReadDataFromPropertyFile("username");
//		String PASSWORD= plib.toReadDataFromPropertyFile("password");	
//		
//		String ProductName=elib.toReadDataFromExcelFile("Sheet5", 1, 0);
//		String TargetSize=elib.toReadDataFromExcelFile("Sheet5", 1, 1);
//		String Price=elib.toReadDataFromExcelFile("Sheet5", 1, 2);
//		
//		WebDriver driver = null;
//		if (BROWSER.equals("chrome")) {
//			ChromeOptions setting=new ChromeOptions();
//			Map<String, Object> prefs= new HashMap<>();
//			prefs.put("profile.password_manager_leak_detection", false);
//			setting.setExperimentalOption("prefs", prefs);
//			driver=new ChromeDriver(setting);
//		}
//		else if (BROWSER.equals("edge")) {
//			driver= new EdgeDriver();
//		}
//		else if (BROWSER.equals("firefox")) {
//			driver= new FirefoxDriver();
//		}
//		slib.maximize(driver);
//		slib.implicitWait(driver);
//		driver.get(URL);
//		driver.findElement(By.id("username")).sendKeys(USERNAME);
//		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
//		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
//		driver.findElement(By.xpath("//a[normalize-space()='Products']")).click();
//		driver.findElement(By.xpath("//span[normalize-space()='Add Product']")).click();
//		driver.findElement(By.xpath("//input[@name='productName']")).sendKeys(ProductName+jlib.randomAlphabet());
//		WebElement targetSize= driver.findElement(By.xpath("//input[@name='quantity']"));
//		targetSize.clear();
//		targetSize.sendKeys(TargetSize+jlib.randomNumber());
//		WebElement price= driver.findElement(By.xpath("//input[@name='price']"));
//		price.clear();
//		price.sendKeys(Price+jlib.randomNumber());
//		WebElement catagory=driver.findElement(By.xpath("//select[@name='productCategory']"));
//		Select select= new Select(catagory);
//		select.selectByContainsVisibleText("Elect");
//		WebElement Vendor=driver.findElement(By.xpath("//select[@name='vendorId']"));
//		Select select1= new Select(Vendor);
//		select1.selectByContainsVisibleText("vendor1");
//		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
//		WebElement toastMsg=driver.findElement(By.xpath("//div[@role='alert']"));
//		slib.explicitWait(driver, toastMsg);
//		String msg= toastMsg.getText();
//		if (msg.contains("Qspyder")) {
//			System.out.println("Product Created");
//		}
//		else {
//			System.out.println("Product Not Created");
//		}
//		WebElement profile=driver.findElement(By.xpath("//div[@class='user-icon']"));
//		slib.clickOnElement(driver, profile);
//		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
//		driver.quit();
//		
//	}
//}














































































































































//package implementation2;
//
//import java.io.FileInputStream;
//import java.io.FileNotFoundException;
//import java.io.IOException;
//import java.time.Duration;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Properties;
//import java.util.Random;
//
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.ss.usermodel.WorkbookFactory;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import genericUtility.ExcelUtility;
//import genericUtility.JavaUtility;
//import genericUtility.PropertyUtility;
//
//public class CreateProductWithMandatoryField {
//	public static void main(String[] args) throws IOException  {
//		PropertyUtility plib=new PropertyUtility();
//		ExcelUtility elib=new ExcelUtility();
//		JavaUtility jlib= new JavaUtility();
//		String BROWSER = plib.toReadDataFromPropertyFile("browser");
//		String URL = plib.toReadDataFromPropertyFile("url");
//		String USERNAME = plib.toReadDataFromPropertyFile("username");
//		String PASSWORD= plib.toReadDataFromPropertyFile("password");	
//		
//		String ProductName=elib.toReadDataFromExcelFile("Sheet5", 1, 0);
//		String TargetSize=elib.toReadDataFromExcelFile("Sheet5", 1, 1);
//		String Price=elib.toReadDataFromExcelFile("Sheet5", 1, 2);
//		
//		WebDriver driver = null;
//		if (BROWSER.equals("chrome")) {
//			ChromeOptions setting=new ChromeOptions();
//			Map<String, Object> prefs= new HashMap<>();
//			prefs.put("profile.password_manager_leak_detection", false);
//			setting.setExperimentalOption("prefs", prefs);
//			driver=new ChromeDriver(setting);
//		}
//		else if (BROWSER.equals("edge")) {
//			driver= new EdgeDriver();
//		}
//		else if (BROWSER.equals("firefox")) {
//			driver= new FirefoxDriver();
//		}
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.get(URL);
//		driver.findElement(By.id("username")).sendKeys(USERNAME);
//		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
//		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
//		driver.findElement(By.xpath("//a[normalize-space()='Products']")).click();
//		driver.findElement(By.xpath("//span[normalize-space()='Add Product']")).click();
//		driver.findElement(By.xpath("//input[@name='productName']")).sendKeys(ProductName+jlib.randomAlphabet());
//		WebElement targetSize= driver.findElement(By.xpath("//input[@name='quantity']"));
//		targetSize.clear();
//		targetSize.sendKeys(TargetSize+jlib.randomNumber());
//		WebElement price= driver.findElement(By.xpath("//input[@name='price']"));
//		price.clear();
//		price.sendKeys(Price+jlib.randomNumber());
//		WebElement catagory=driver.findElement(By.xpath("//select[@name='productCategory']"));
//		Select select= new Select(catagory);
//		select.selectByContainsVisibleText("Elect");
//		WebElement Vendor=driver.findElement(By.xpath("//select[@name='vendorId']"));
//		Select select1= new Select(Vendor);
//		select1.selectByContainsVisibleText("vendor1");
//		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
//		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement toastMsg=driver.findElement(By.xpath("//div[@role='alert']"));
//		wait.until(ExpectedConditions.visibilityOf(toastMsg));
//		String msg= toastMsg.getText();
//		if (msg.contains("Qspy")) {
//			System.out.println("Product Created");
//		}
//		else {
//			System.out.println("Produc Not Created");
//		}
//		WebElement profile=driver.findElement(By.xpath("//div[@class='user-icon']"));
//		Actions act= new Actions(driver);
//		act.moveToElement(profile).click().build().perform();
//		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
//		driver.quit();
//		
//	}
//}





































//package implementation2;
//
//import java.io.FileInputStream;
//import java.io.FileNotFoundException;
//import java.io.IOException;
//import java.time.Duration;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Properties;
//import java.util.Random;
//
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.ss.usermodel.WorkbookFactory;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import genericUtility.ExcelUtility;
//import genericUtility.PropertyUtility;
//
//public class CreateProductWithMandatoryField {
//	public static void main(String[] args) throws IOException  {
//		PropertyUtility plib=new PropertyUtility();
//		ExcelUtility elib=new ExcelUtility();
//		Random rand=new Random();
//		int RandNumber = rand.nextInt(10);
//		char upper=(char)('A'+rand.nextInt(26));
//		String RandomAlphabet=" "+upper;
//		
//		String BROWSER = plib.toReadDataFromPropertyFile("browser");
//		String URL = plib.toReadDataFromPropertyFile("url");
//		String USERNAME = plib.toReadDataFromPropertyFile("username");
//		String PASSWORD= plib.toReadDataFromPropertyFile("password");	
//		
//		String ProductName=elib.toReadDataFromExcelFile("Sheet5", 1, 0);
//		String TargetSize=elib.toReadDataFromExcelFile("Sheet5", 1, 1);
//		String Price=elib.toReadDataFromExcelFile("Sheet5", 1, 2);
//		
//		WebDriver driver = null;
//		if (BROWSER.equals("chrome")) {
//			ChromeOptions setting=new ChromeOptions();
//			Map<String, Object> prefs= new HashMap<>();
//			prefs.put("profile.password_manager_leak_detection", false);
//			setting.setExperimentalOption("prefs", prefs);
//			driver=new ChromeDriver(setting);
//		}
//		else if (BROWSER.equals("edge")) {
//			driver= new EdgeDriver();
//		}
//		else if (BROWSER.equals("firefox")) {
//			driver= new FirefoxDriver();
//		}
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.get(URL);
//		driver.findElement(By.id("username")).sendKeys(USERNAME);
//		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
//		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
//		driver.findElement(By.xpath("//a[normalize-space()='Products']")).click();
//		driver.findElement(By.xpath("//span[normalize-space()='Add Product']")).click();
//		driver.findElement(By.xpath("//input[@name='productName']")).sendKeys(ProductName+RandomAlphabet);
//		WebElement targetSize= driver.findElement(By.xpath("//input[@name='quantity']"));
//		targetSize.clear();
//		targetSize.sendKeys(TargetSize+RandNumber);
//		WebElement price= driver.findElement(By.xpath("//input[@name='price']"));
//		price.clear();
//		price.sendKeys(Price+RandNumber);
//		WebElement catagory=driver.findElement(By.xpath("//select[@name='productCategory']"));
//		Select select= new Select(catagory);
//		select.selectByContainsVisibleText("Elect");
//		WebElement Vendor=driver.findElement(By.xpath("//select[@name='vendorId']"));
//		Select select1= new Select(Vendor);
//		select1.selectByContainsVisibleText("vendor1");
//		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
//		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement toastMsg=driver.findElement(By.xpath("//div[@role='alert']"));
//		wait.until(ExpectedConditions.visibilityOf(toastMsg));
//		String msg= toastMsg.getText();
//		if (msg.contains("mixjuice")) {  
//			System.out.println("Product  Created");
//		}
//		else {
//			System.out.println("Product Not Created");
//		}
//		WebElement profile=driver.findElement(By.xpath("//div[@class='user-icon']"));
//		Actions act= new Actions(driver);
//		act.moveToElement(profile).click().build().perform();
//		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
//		driver.quit();
//		
//	}
//}