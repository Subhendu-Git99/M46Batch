package hardcoding;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateProductWithMandatoryField {
	public static void main(String[] args)  {
		ChromeOptions setting=new ChromeOptions();
		Map<String, Object> prefs= new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		setting.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(setting);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Products']")).click();
		driver.findElement(By.xpath("//span[normalize-space()='Add Product']")).click();
		driver.findElement(By.xpath("//input[@name='productName']")).sendKeys("Tiger");
		WebElement targetSize= driver.findElement(By.xpath("//input[@name='quantity']"));
		targetSize.clear();
		targetSize.sendKeys("7");
		WebElement price= driver.findElement(By.xpath("//input[@name='price']"));
		price.clear();
		price.sendKeys("3");
		WebElement catagory=driver.findElement(By.xpath("//select[@name='productCategory']"));
		Select select= new Select(catagory);
		select.selectByContainsVisibleText("Appa");
		WebElement Vendor=driver.findElement(By.xpath("//select[@name='vendorId']"));
		Select select1= new Select(Vendor);
		select1.selectByContainsVisibleText("vendor1");
		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement toastMsg=driver.findElement(By.xpath("//div[@role='alert']"));
		wait.until(ExpectedConditions.visibilityOf(toastMsg));
		String msg= toastMsg.getText();
		if (msg.contains("Tiger")) {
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