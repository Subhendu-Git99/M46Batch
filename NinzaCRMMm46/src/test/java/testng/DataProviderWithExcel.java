   package testng;

	import java.io.FileInputStream;
	import java.io.IOException;
	import java.time.Duration;

	import org.apache.poi.EncryptedDocumentException;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.DataProvider;
	import org.testng.annotations.Test;

	public class DataProviderWithExcel {
		@Test(dataProvider = "logindetails")
		public void demo(String UN, String PWD) {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("http://49.249.28.218:8098/");
			driver.findElement(By.id("username")).sendKeys(UN);
			driver.findElement(By.id("inputPassword")).sendKeys(PWD);
		}
	@DataProvider
		public Object[][] logindetails() throws EncryptedDocumentException, IOException{
			FileInputStream fis=new FileInputStream("./src/test/resources/M46.xlsx");
			Workbook wb=WorkbookFactory.create(fis);
			Sheet sh=wb.getSheet("Sheet8");
			int rowcount=sh.getLastRowNum();
			Object[][] objarr=new Object[rowcount][2];
			
			for(int i=0;i<rowcount;i++) {
				objarr[i][0]=sh.getRow(i+1).getCell(0).getStringCellValue();
				objarr[i][1]=sh.getRow(i+1).getCell(1).getStringCellValue();
				
			}
			return objarr;
			
		}

	}

