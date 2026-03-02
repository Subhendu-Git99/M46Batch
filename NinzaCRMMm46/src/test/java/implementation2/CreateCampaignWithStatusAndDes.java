package implementation2;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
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
import pom.CreateCampaignPage;
import pom.HomePage;
import pom.LoginPage;

public class CreateCampaignWithStatusAndDes {
	public static void main(String[] args) throws IOException {
		PropertyUtility plib=new PropertyUtility();
		ExcelUtility elib=new ExcelUtility();
		JavaUtility jlib= new JavaUtility();
		SeleniumUtility slib= new SeleniumUtility();
		String BROWSER = plib.toReadDataFromPropertyFile("browser");
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME = plib.toReadDataFromPropertyFile("username");
		String PASSWORD= plib.toReadDataFromPropertyFile("password");
		String CampaignName=elib.toReadDataFromExcelFile("Sheet4", 1, 0);
		String Status=elib.toReadDataFromExcelFile("Sheet4", 1, 1);
		String Description=elib.toReadDataFromExcelFile("Sheet4", 1, 2);
		String TARGETSIZE=elib.toReadDataFromExcelFile("Sheet4", 1, 3);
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
		hp.getCreatecampaign().click();
		//Create Campaign Name
		CreateCampaignPage cc=new CreateCampaignPage(driver);
		cc.getCampaignname().sendKeys(CampaignName+jlib.randomAlphabet());
		WebElement targetSize= cc.getTargetsize(); 
		targetSize.clear();
		targetSize.sendKeys(TARGETSIZE);
		cc.getCampaignstatus().sendKeys(Status);
		cc.getDescription().sendKeys(Description);		
		cc.getButton().click();
		WebElement toastMsg= hp.getToastmsg(); 
		slib.explicitWait(driver, toastMsg);
		String msg= toastMsg.getText();
		if (msg.contains(CampaignName)) {
			System.out.println("Campaign Is Created");
			}
		else {
			System.out.println("Campaign Is Not Created");
			}
		WebElement profile=hp.getProfile();
		slib.clickOnElement(driver, profile);
		hp.getLogout().click();
		driver.quit();
	}
}



































































































//package implementation2;
//
//import java.io.IOException;
//import java.util.HashMap;
//import java.util.Map;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import genericUtility.ExcelUtility;
//import genericUtility.JavaUtility;
//import genericUtility.PropertyUtility;
//import genericUtility.SeleniumUtility;
//
//public class CreateCampaignWithStatusAndDes {
//	public static void main(String[] args) throws IOException {
//		PropertyUtility plib=new PropertyUtility();
//		ExcelUtility elib=new ExcelUtility();
//		JavaUtility jlib= new JavaUtility();
//		SeleniumUtility slib= new SeleniumUtility();
//		String BROWSER = plib.toReadDataFromPropertyFile("browser");
//		String URL = plib.toReadDataFromPropertyFile("url");
//		String USERNAME = plib.toReadDataFromPropertyFile("username");
//		String PASSWORD= plib.toReadDataFromPropertyFile("password");
//		String CampaignName=elib.toReadDataFromExcelFile("Sheet4", 1, 0);
//		String Status=elib.toReadDataFromExcelFile("Sheet4", 1, 1);
//		String Description=elib.toReadDataFromExcelFile("Sheet4", 1, 2);
//		String TARGETSIZE=elib.toReadDataFromExcelFile("Sheet4", 1, 3);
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
//		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
//		driver.findElement(By.name("campaignName")).sendKeys(CampaignName+jlib.randomAlphabet());
//		WebElement targetSize= driver.findElement(By.name("targetSize"));
//		targetSize.clear();
//		targetSize.sendKeys(TARGETSIZE);
//		driver.findElement(By.xpath("//input[@name='campaignStatus']")).sendKeys(Status);
//		driver.findElement(By.xpath("//textarea[@name='description']")).sendKeys(Description);
//		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
//		WebElement toastMsg=driver.findElement(By.xpath("//div[@role='alert']"));
//		slib.explicitWait(driver, toastMsg);
//		String msg= toastMsg.getText();
//		if (msg.contains(CampaignName)) {
//			System.out.println("Campaign  Created");
//		}
//		else {
//			System.out.println("Campaign Not Created");
//		}
//		WebElement profile=driver.findElement(By.xpath("//div[@class='user-icon']"));
//		slib.clickOnElement(driver, profile);
//		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
//		driver.quit();
//	}
//}
//





















































































































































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
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import genericUtility.ExcelUtility;
//import genericUtility.JavaUtility;
//import genericUtility.PropertyUtility;
//
//public class CreateCampaignWithStatusAndDes {
//	public static void main(String[] args) throws IOException {
//		PropertyUtility plib=new PropertyUtility();
//		ExcelUtility elib=new ExcelUtility();
//		JavaUtility jlib= new JavaUtility();
//		String BROWSER = plib.toReadDataFromPropertyFile("browser");
//		String URL = plib.toReadDataFromPropertyFile("url");
//		String USERNAME = plib.toReadDataFromPropertyFile("username");
//		String PASSWORD= plib.toReadDataFromPropertyFile("password");
//		
//		String CampaignName=elib.toReadDataFromExcelFile("Sheet4", 1, 0);
//		String Status=elib.toReadDataFromExcelFile("Sheet4", 1, 1);
//		String Description=elib.toReadDataFromExcelFile("Sheet4", 1, 2);
//		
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
//		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
//		driver.findElement(By.name("campaignName")).sendKeys(CampaignName+jlib.randomAlphabet());
//		driver.findElement(By.xpath("//input[@name='campaignStatus']")).sendKeys(Status+jlib.randomAlphabet());
//		driver.findElement(By.xpath("//textarea[@name='description']")).sendKeys(Description+jlib.randomAlphabet());
//		WebElement targetSize= driver.findElement(By.name("targetSize"));
//		targetSize.clear();
//		targetSize.sendKeys("2");
//		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
//		WebElement toastMsg=driver.findElement(By.xpath("//div[@role='alert']"));
//		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.visibilityOf(toastMsg));
//		String msg= toastMsg.getText();
//		if (msg.contains("Ninxbhu")) {
//			System.out.println("Campaign Created");
//		}
//		else {
//			System.out.println("Campaign  Not Created");
//		}
//		WebElement profile=driver.findElement(By.xpath("//div[@class='user-icon']"));
//		Actions act= new Actions(driver);
//		act.moveToElement(profile).click().build().perform();
//		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
//		driver.quit();
//	}
//}
//
//




























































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
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import genericUtility.ExcelUtility;
//import genericUtility.PropertyUtility;
//
//public class CreateCampaignWithStatusAndDes {
//	public static void main(String[] args) throws IOException {
//		PropertyUtility plib=new PropertyUtility();
//		ExcelUtility elib=new ExcelUtility();
//		Random rand= new Random();
//		char upper=(char)('A'+rand.nextInt(26));
//		String RandomAlphabet=" "+upper;
//		
//		String BROWSER = plib.toReadDataFromPropertyFile("browser");
//		String URL = plib.toReadDataFromPropertyFile("url");
//		String USERNAME = plib.toReadDataFromPropertyFile("username");
//		String PASSWORD= plib.toReadDataFromPropertyFile("password");
//		
//		String CampaignName=elib.toReadDataFromExcelFile("Sheet4", 1, 0);
//		String Status=elib.toReadDataFromExcelFile("Sheet4", 1, 1);
//		String Description=elib.toReadDataFromExcelFile("Sheet4", 1, 2);
//		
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
//		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
//		driver.findElement(By.name("campaignName")).sendKeys(CampaignName+RandomAlphabet);
//		driver.findElement(By.xpath("//input[@name='campaignStatus']")).sendKeys(Status+RandomAlphabet);
//		driver.findElement(By.xpath("//textarea[@name='description']")).sendKeys(Description+RandomAlphabet);
//		WebElement targetSize= driver.findElement(By.name("targetSize"));
//		targetSize.clear();
//		targetSize.sendKeys("2");
//		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
//		WebElement toastMsg=driver.findElement(By.xpath("//div[@role='alert']"));
//		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.visibilityOf(toastMsg));
//		String msg= toastMsg.getText();
//		if (msg.contains("Ninxbhu")) {
//			System.out.println("Campaign Is Created");
//		}
//		else {
//			System.out.println("Campaign Is Not Created");
//		}
//		WebElement profile=driver.findElement(By.xpath("//div[@class='user-icon']"));
//		Actions act= new Actions(driver);
//		act.moveToElement(profile).click().build().perform();
//		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
//		driver.quit();
//	}
//}