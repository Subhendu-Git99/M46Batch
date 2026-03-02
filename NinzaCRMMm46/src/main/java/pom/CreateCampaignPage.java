package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {
	public  CreateCampaignPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//input[@name='campaignName']")
	 private WebElement campaignname;
	@FindBy(xpath = "//input[@name='campaignStatus']")
	private WebElement campaignstatus;
	@FindBy(xpath = "//input[@name='targetSize']")
	private WebElement targetsize;
	@FindBy(xpath = "//input[@name='expectedCloseDate']")
	private WebElement expectedadte;
	@FindBy(xpath = "//textarea[@name='description']")
	private WebElement description;
	@FindBy (xpath = "//button[normalize-space()='Create Campaign']")
	private WebElement button;
	public WebElement getCampaignname() {
		return campaignname;
	}
	public void setCampaignname(WebElement campaignname) {
		this.campaignname = campaignname;
	}
	public WebElement getCampaignstatus() {
		return campaignstatus;
	}
	public void setCampaignstatus(WebElement campaignstatus) {
		this.campaignstatus = campaignstatus;
	}
	public WebElement getTargetsize() {
		return targetsize;
	}
	public void setTargetsize(WebElement targetsize) {
		this.targetsize = targetsize;
	}
	public WebElement getExpectedadte() {
		return expectedadte;
	}
	public void setExpectedadte(WebElement expectedadte) {
		this.expectedadte = expectedadte;
	}
	public WebElement getDescription() {
		return description;
	}
	public void setDescription(WebElement description) {
		this.description = description;
	}
	public WebElement getButton() {
		return button;
	}
	public void setButton(WebElement button) {
		this.button = button;
	}
	
}