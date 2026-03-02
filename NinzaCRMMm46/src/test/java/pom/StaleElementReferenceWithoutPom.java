package pom;

import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class StaleElementReferenceWithoutPom {
		public static void main(String[] args) {
			WebDriver driver= new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://www.instagram.com/");
			WebElement UN=driver.findElement(By.name("email"));
			driver.navigate().refresh();
			UN.sendKeys("Bishal");
		}
	}


