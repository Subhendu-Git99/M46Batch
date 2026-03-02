package genericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumUtility {

	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();	
	}
	public void implicitWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
		public void explicitWait(WebDriver driver, WebElement ele) {
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(ele));
}
		public void selectByIndex (WebElement ele, int index) {
			Select sel=new Select(ele);
            sel.selectByIndex(index);
		}
        public void selectByValue(WebElement ele, String value) {
        	Select sel=new Select(ele);
            sel.selectByValue(value);
        }
        public void selectByVisibleText (WebElement ele, String text) {
           Select sel=new Select(ele);
           sel.selectByVisibleText(text);
        }
        public void mousehover (WebDriver driver, WebElement ele) {
        	Actions act=new Actions (driver);
            act.moveToElement(ele).perform();	
        }
        public void clickOnElement(WebDriver driver, WebElement ele) {
            Actions act=new Actions (driver);
    		act.moveToElement(ele).click().perform();
        }
        public void doubleClick(WebDriver driver, WebElement ele) {
            Actions act=new Actions(driver);
            act.doubleClick(ele).perform();
      		}
    	public void rightClick(WebDriver driver, WebElement ele) {
            Actions act=new Actions(driver);
            act.contextClick(ele).perform();
            }
        		
}
        	
        	
        		

        		

        	
        		

        
        
