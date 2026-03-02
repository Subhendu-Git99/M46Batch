package dataDrivenTesting;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ReadingDataFromJsonAndLogin {

	public static void main(String[] args) throws IOException, ParseException {
		FileReader reader=new FileReader("./src/test/resources/commondata.json");
		JSONParser jsonparser=new JSONParser();
		Object javaobject = jsonparser.parse(reader);//create 
		JSONObject obj=(JSONObject)javaobject;// object typecasting
		
		String BROWSER=obj.get("browser").toString();//return type convert to string
		String URL=obj.get("url").toString();
		String USERNAME=obj.get("username").toString();
		String PASSWORD=obj.get("password").toString();
		
		ChromeOptions setting=new ChromeOptions();
		Map<String, Object> prefs= new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		setting.setExperimentalOption("prefs", prefs);
		WebDriver driver=null;
		if (BROWSER.equals("chrome")) {
			driver=new ChromeDriver(setting);
		}
		else if (BROWSER.equals("edge")) {
			driver=new ChromeDriver(setting);
		}
		else if (BROWSER.equals("firefox")) {
			driver=new ChromeDriver(setting);
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	}
}
