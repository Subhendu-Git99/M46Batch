package hardcoding;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignWithExpectedDate {
	public static void main(String[] args) {
		ChromeOptions setting=new ChromeOptions();
		Map<String, Object> prefs= new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		setting.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(setting);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys("NinzaProjectZoom");
		WebElement targetSize= driver.findElement(By.name("targetSize"));
		targetSize.clear();
		targetSize.sendKeys("6");
		
		Date d= new Date();
		SimpleDateFormat simple = new SimpleDateFormat("dd-MM-yyyy");
		simple.format(d);
		Calendar cal= simple.getCalendar();
		cal.add(Calendar.DAY_OF_YEAR, 200);
		String expectedCloseDate = simple.format(cal.getTime());
		
		driver.findElement(By.name("expectedCloseDate")).sendKeys(expectedCloseDate);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement toastMsg=driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastMsg));
		String msg= toastMsg.getText();
		if (msg.contains("NinzaProjectZoom")) {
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