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
	import org.openqa.selenium.support.ui.WebDriverWait;

	public class CreateCampaignWithStatusAndDescription 
	{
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
			driver.findElement(By.name("campaignName")).sendKeys("NinzaKumar");
			driver.findElement(By.xpath("//input[@name='campaignStatus']")).sendKeys("Active");
			driver.findElement(By.xpath("//textarea[@name='description']")).sendKeys("NinzaFull");
			WebElement targetSize= driver.findElement(By.name("targetSize"));
			targetSize.clear();
			targetSize.sendKeys("8");
			driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
			WebElement toastMsg=driver.findElement(By.xpath("//div[@role='alert']"));
			WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(12));
			wait.until(ExpectedConditions.visibilityOf(toastMsg));
			String msg= toastMsg.getText();
			if (msg.contains("NinzaFulL")) {
				System.out.println("Campaign Created");
			}
			else {
				System.out.println("Campaign Not Created");
			}
			WebElement profile=driver.findElement(By.xpath("//div[@class='user-icon']"));
			Actions act= new Actions(driver);
			act.moveToElement(profile).click().build().perform();
			driver.findElement(By.xpath("//div[text()='Logout ']")).click();
			driver.quit();
		}
	}

