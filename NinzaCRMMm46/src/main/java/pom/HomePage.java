package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	public WebDriver driver;
	public  HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	@FindBy(xpath = "//span[normalize-space()='Create Campaign']")
	private WebElement createcampaign;
	@FindBy(xpath = "//a[normalize-space()='Products']")
	private WebElement product;
	@FindBy(xpath = "//div[@class='user-icon']//*[name()='svg']")
	private WebElement profile;
	@FindBy(xpath = "//div[@class='dropdown-item logout']")
	private WebElement logout;
	@FindBy(xpath = "//div[@role='alert']")
	private WebElement toastmsg;
	public WebElement getCreatecampaign() {
		return createcampaign;
	}
	public void setCreatecampaign(WebElement createcampaign) {
		this.createcampaign = createcampaign;
	}
	public WebElement getProduct() {
		return product;
	}
	public void setProduct(WebElement product) {
		this.product = product;
	}
	public WebElement getProfile() {
		return profile;
	}
	public void setProfile(WebElement profile) {
		this.profile = profile;
	}
	public WebElement getLogout() {
		return logout;
	}
	public void setLogout(WebElement logout) {
		this.logout = logout;
	}
	public WebElement getToastmsg() {
		return toastmsg;
	}
	public void setToastmsg(WebElement toastmsg) {
		this.toastmsg = toastmsg;
	}
	public WebElement getUsericon() {
		return null;
	}
	
}