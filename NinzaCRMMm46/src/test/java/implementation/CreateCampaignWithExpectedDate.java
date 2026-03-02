package implementation;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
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
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignWithExpectedDate {
	public static void main(String[] args) throws IOException {
		
	
		FileInputStream fis= new FileInputStream("./src/test/resources/commondata.properties");
		Properties prop=new Properties();
		prop.load(fis);
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		String PASSWORD=  prop.getProperty("password");
		FileInputStream fis1= new FileInputStream("./src\\test\\resources\\M46.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh= wb.getSheet("Sheet2");
		String CampaignName=sh.getRow(1).getCell(0).getStringCellValue();
		String TargetSize=sh.getRow(1).getCell(1).getStringCellValue();
		String Status=sh.getRow(1).getCell(2).getStringCellValue();
		String Description=sh.getRow(1).getCell(3).getStringCellValue();
		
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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys(CampaignName);
		WebElement TargetSize1= driver.findElement(By.name("targetSize"));
		TargetSize1.clear();
		TargetSize1.sendKeys(TargetSize);
		driver.findElement(By.xpath("//input[@name='campaignStatus']")).sendKeys(Status);
		driver.findElement(By.xpath("//textarea[@name='description']")).sendKeys(Description);
		
		Date d= new Date();
		SimpleDateFormat simple = new SimpleDateFormat("dd-MM-yyyy");
		simple.format(d);
		Calendar cal= simple.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 45);
		String expectedCloseDate = simple.format(cal.getTime());
		
		driver.findElement(By.name("expectedCloseDate")).sendKeys(expectedCloseDate);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement toastMsg=driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastMsg));
		String msg= toastMsg.getText();
		if (msg.contains("Zoo")) {
			System.out.println("Campaign Is Created");
		}
		else {
			System.out.println("Campaign Is Not Created");
		}
		WebElement profile=driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act= new Actions(driver);
		act.moveToElement(profile).click().build().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.quit();
	}
}