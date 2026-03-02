package config;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.SeleniumUtility;
import pom.HomePage;
import pom.LoginPage;

public class BaseClass {
	public static WebDriver sdriver=null; //listener
	public PropertyUtility plib=new PropertyUtility();
	public ExcelUtility elib=new ExcelUtility();
	public JavaUtility jlib=new JavaUtility();
	public SeleniumUtility slib= new SeleniumUtility();
	public WebDriver driver = null;
		
		@BeforeSuite(groups = {"smoke","regression"})
		public void beforesuite() {
			Reporter.log("Establish db connection -- before suite", true);
		}
		@AfterSuite(groups = {"smoke","regression"})
		public void aftersuite() {
			Reporter.log("Closing db connection -- after suite", true);
		}
		@BeforeTest(groups = {"smoke","regression"})
		public void beforetest() {
			Reporter.log("Used for parallel testing -- before test", true);
		}
		@AfterTest(groups = {"smoke","regression"})
		public void aftertest() {
			Reporter.log("Used for parallel testing -- after test", true);
		}
	//	@Parameters("BROWSER")						//this is use for cross browsing testing
		@BeforeClass(groups = {"smoke","regression"})
		//public void beforeclass(String browser) throws IOException {		//this is also use for cross browsing testing
		public void beforeclass() throws IOException {
			 String BROWSER=System.getProperty("browser");
//			String BROWSER = plib.toReadDataFromPropertyFile("browser");
//			String BROWSER=browser;							//this line is also use for cross browsing testing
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
			sdriver=driver;
			slib.maximize(driver);
			slib.implicitWait(driver);
		}
		@AfterClass(groups = {"smoke","regression"})
		public void afterclass() {
			driver.quit();
		}
		@BeforeMethod(groups = {"smoke","regression"})
		public void beforemethod() throws IOException {
			String URL = plib.toReadDataFromPropertyFile("url");
			String USERNAME = plib.toReadDataFromPropertyFile("username");
			String PASSWORD= plib.toReadDataFromPropertyFile("password");
			driver.get(URL);
			//Login Page
			LoginPage lp= new LoginPage(driver);
			lp.getUn().sendKeys(USERNAME);
			lp.getPwd().sendKeys(PASSWORD);
			lp.getLoginbutton().click();
		}
		@AfterMethod(groups = {"smoke","regression"})
		public void aftermethod() {
			//Home Page
			HomePage hp= new HomePage(driver);
			WebElement profile=hp.getProfile();
			slib.clickOnElement(driver, profile);
			hp.getLogout().click();
		}
}