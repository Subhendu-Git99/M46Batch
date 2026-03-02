package testng;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SoftAssert {
	@Test
	public void demo() {
		String expectedTitle="Ninza";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://49.249.28.218:8098/");
		String actualTitle=driver.getTitle();
		SoftAssert Soft= new SoftAssert();
		Soft.assertEquals(actualTitle, expectedTitle);
		System.out.println("Hello");
		Soft.assertAll();
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	private void assertAll() {
		// TODO Auto-generated method stub
		
	}

	private void assertEquals(String actualTitle, String expectedTitle) {
		// TODO Auto-generated method stub
		
	}

	
	}

