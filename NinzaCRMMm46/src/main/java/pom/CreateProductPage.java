package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateProductPage {
	public  CreateProductPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//span[normalize-space()='Add Product']")
	private WebElement addproduct;
	@FindBy(xpath = "//input[@name='productName']")
	private WebElement productname;
	@FindBy(xpath = "//select[@name='productCategory']")
	private WebElement productcategory;
	@FindBy(xpath = "//input[@name='quantity']")
	private WebElement quantity;
	@FindBy (xpath = "//input[@name='price']")
	private WebElement price;
	@FindBy(xpath = "//select[@name='vendorId']")
	private WebElement vendor;
	@FindBy(xpath = "//button[normalize-space()='Add']")
	private WebElement add;
	public WebElement getAddproduct() {
		return addproduct;
	}
	public void setAddproduct(WebElement addproduct) {
		this.addproduct = addproduct;
	}
	public WebElement getProductname() {
		return productname;
	}
	public void setProductname(WebElement productname) {
		this.productname = productname;
	}
	public WebElement getProductcategory() {
		return productcategory;
	}
	public void setProductcategory(WebElement productcategory) {
		this.productcategory = productcategory;
	}
	public WebElement getQuantity() {
		return quantity;
	}
	public void setQuantity(WebElement quantity) {
		this.quantity = quantity;
	}
	public WebElement getPrice() {
		return price;
	}
	public void setPrice(WebElement price) {
		this.price = price;
	}
	public WebElement getVendor() {
		return vendor;
	}
	public void setVendor(WebElement vendor) {
		this.vendor = vendor;
	}
	public WebElement getAdd() {
		return add;
	}
	public void setAdd(WebElement add) {
		this.add = add;
	}
	
	
}
