package hardcoding;


	import java.time.Duration;
	import java.util.Set;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.Select;
	import org.openqa.selenium.support.ui.WebDriverWait;

	public class AssignmentProgramme1 {
		public static void main(String[] args) throws InterruptedException {
			WebDriver driver= new EdgeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("http://49.249.28.218:8098/");
			driver.findElement(By.id("username")).sendKeys("rmgyantra");
			driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
			driver.findElement(By.xpath("//button[text()='Sign In']")).click();
			driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
			driver.findElement(By.name("campaignName")).sendKeys("NinzaSubhendu");
			WebElement targetSize= driver.findElement(By.name("targetSize"));
			targetSize.clear();
			targetSize.sendKeys("8");
			driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//button[text()='✖︎']")).click();
			driver.findElement(By.xpath("//a[normalize-space()='Contacts']")).click();
			driver.findElement(By.xpath("//span[normalize-space()='Create Contact']")).click();
			driver.findElement(By.xpath("//input[@name='organizationName']")).sendKeys("Zoo");
			driver.findElement(By.xpath("//input[@name='title']")).sendKeys("Sahoo");
			driver.findElement(By.xpath("//input[@name='contactName']")).sendKeys("Tiger");
			driver.findElement(By.xpath("//input[@name='mobile']")).sendKeys("1234567890");
			driver.findElement(By.xpath("//div[@class='form-group']//div//button[@type='button']//*[name()='svg']")).click();
			Thread.sleep(5000);
			
			Set<String> allWindowHandle=driver.getWindowHandles();
			for(String s:allWindowHandle)
			{
				driver.switchTo().window(s);
				if(driver.getTitle().contains(s))
				{
					Select select= new Select(driver.findElement(By.xpath("//div[@class=\"search-container\"]//select")));
					select.selectByContainsVisibleText("Campaign Name");
				}
			}
			driver.findElement(By.xpath("//option[text()='Campaign Name']")).click();
			driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("NinzaSubhendu");
			driver.findElement(By.xpath("//button[text()='Select']")).click();
			allWindowHandle=driver.getWindowHandles();
			for(String s:allWindowHandle)
			{
				driver.switchTo().window(s);
				if(driver.getTitle().contains("Ninza"))
				driver.findElement(By.xpath("//button[text()='Create Contact']")).click();
			}
			WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement toastMsg=driver.findElement(By.xpath("//div[@role='alert']"));
			wait.until(ExpectedConditions.visibilityOf(toastMsg));
			String msg= toastMsg.getText();
			if (msg.contains("Tiger")) {
				System.out.println("Contact  Created");
			}
			else {
				System.out.println("Contact Not Created");
			}
			WebElement profile=driver.findElement(By.xpath("//div[@class='user-icon']"));
			Actions act= new Actions(driver);
			act.moveToElement(profile).click().build().perform();
			driver.findElement(By.xpath("//div[text()='Logout ']")).click();
			driver.quit();
		}
	}
	

