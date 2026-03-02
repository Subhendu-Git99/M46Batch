package implementation;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateProductWithMandatoryField {
	public static void main(String[] args) throws IOException  {
		Random rand=new Random();
		int RandNumber = rand.nextInt(10);
		char upper=(char)('A'+rand.nextInt(26));
		String RandomAlphabet=" "+upper;
		FileInputStream fis= new FileInputStream("./src/test/resources/commondata.properties");
		Properties prop=new Properties();
		prop.load(fis);
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		String PASSWORD=  prop.getProperty("password");
		
		FileInputStream fis1= new FileInputStream("./src/test/resources/M46.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh= wb.getSheet("Sheet5");
		String ProductName=sh.getRow(1).getCell(0).getStringCellValue();
		String TargetSize=sh.getRow(1).getCell(1).getStringCellValue();
		String Price=sh.getRow(1).getCell(2).getStringCellValue();
		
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
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Products']")).click();
		driver.findElement(By.xpath("//span[normalize-space()='Add Product']")).click();
		driver.findElement(By.xpath("//input[@name='productName']")).sendKeys(ProductName+RandomAlphabet);
		WebElement targetSize= driver.findElement(By.xpath("//input[@name='quantity']"));
		targetSize.clear();
		targetSize.sendKeys(TargetSize+RandNumber);
		WebElement price= driver.findElement(By.xpath("//input[@name='price']"));
		price.clear();
		price.sendKeys(Price+RandNumber);
		WebElement catagory=driver.findElement(By.xpath("//select[@name='productCategory']"));
		Select select= new Select(catagory);
		select.selectByContainsVisibleText("Elect");
		WebElement Vendor=driver.findElement(By.xpath("//select[@name='vendorId']"));
		Select select1= new Select(Vendor);
		select1.selectByContainsVisibleText("vendor1");
		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement toastMsg=driver.findElement(By.xpath("//div[@role='alert']"));
		wait.until(ExpectedConditions.visibilityOf(toastMsg));
		String msg= toastMsg.getText();
		if (msg.contains("mixjuice2")) {
			System.out.println("Product Created");
		}
		else {
			System.out.println("Product Not Created");
		}
		WebElement profile=driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act= new Actions(driver);
		act.moveToElement(profile).click().build().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.quit();
		
	}
}