package listner;

import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import config.BaseClass;

public class ListenerImplimentation implements ITestListener, ISuiteListener{
	ExtentReports report;
	ExtentTest test;
		@Override
	public void onStart(ISuite suite) {
			Date d = new Date();
			String newdate = d.toString().replace("", "").replace(":", "");
			ExtentSparkReporter spark= new ExtentSparkReporter("./AdvanceReport/NinzaReport_"+ newdate +".html");
			spark.config().setDocumentTitle("NinzaCRM");
			spark.config().setReportName("CRM");
			spark.config().setTheme(Theme.DARK);
			 report= new ExtentReports();
			report.attachReporter(spark);
			report.setSystemInfo("browser", "chrome");
			report.setSystemInfo("os", "window10");
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
	}

		@Override
		public void onTestStart(ITestResult result) {
			Reporter.log("execution started",true);
			test= report.createTest(result.getMethod().getMethodName());
			test.log(Status.INFO, "Execution Started");
			
		}

		@Override
		public void onTestSuccess(ITestResult result) {
			Reporter.log("execution completed succesfully",true);
			test.log(Status.PASS, "Execution Sucessfully");
			
		}

		@Override
		public void onTestFailure(ITestResult result) {
			String testcasename=result.getMethod().getMethodName();
			test.log(Status.FAIL, "Execution Failed");
			Date d = new Date();
			String newdate = d.toString().replace("", "").replaceAll(":", "");
			TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;
//			File temp = ts.getScreenshotAs(OutputType.FILE);								//this is use for sreenshot programme
//			File prem = new File("./ScreenShot/ninza_"+newdate+".png");     			
//	        try {
//				FileHandler.copy(temp, prem);
//			} catch (IOException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
			String src= ts.getScreenshotAs(OutputType.BASE64);
			test.addScreenCaptureFromBase64String(src,testcasename+newdate);
			
			
		}

		@Override
		public void onTestSkipped(ITestResult result) {
			test.log(Status.SKIP, "Execution Skipped");
			Reporter.log("execution got skipped",true);
			
		}

}