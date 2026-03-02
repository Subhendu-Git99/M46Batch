package testng;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class ScreenShot {
	@Test
	
	public void demo() throws IOException {
		Date d = new Date();
		String newdate = d.toString().replace("", "_").replaceAll(":", "_");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8098/");
		TakesScreenshot ts=(TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File prem = new File("./Screenshot/ninza_"+newdate+".png");
        FileHandler.copy(temp, prem);

		
	}
	
}