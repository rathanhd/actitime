package com.actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TaskPage 
{
		@FindBy(xpath="//div[text()='Add New']")
		private WebElement addNewBtn;
		@FindBy(xpath="//div[text()='+ New Customer']")
		private WebElement newCustBtn;
		@FindBy(id="customerLightBox_nameField")
		private WebElement custNameTbx;
		@FindBy(id="customerLightBox_descriptionField")
		private WebElement custDescTbx;
		@FindBy(id="customeLightBox_customerSelectorPlaceholder")
		private WebElement custDropdown;
		@FindBy(linkText ="Our Comapany")
		private WebElement ourComapnyLink;
		@FindBy(xpath="//span[text()='Create Customer']")
		private WebElement createCustBtn;
		@FindBy(className="innerHtml")
		private WebElement verificationMsgPopup;
		public TaskPage(WebDriver driver)
		{
			PageFactory.initElements(driver,this);
		}
		public WebElement getAddNewBtn() {
			return addNewBtn;
		}
		public WebElement getNewCustBtn() {
			return newCustBtn;
		}
		public WebElement getCustNameTbx() {
			return custNameTbx;
		}
		public WebElement getCustDescTbx() {
			return custDescTbx;
		}
		public WebElement getCustDropdown() {
			return custDropdown;
		}
		public WebElement getOurComapnyLink() {
			return ourComapnyLink;
		}
		public WebElement getCreateCustBtn() {
			return createCustBtn;
		}
		public WebElement getVerificationMsgPopup() {
			return verificationMsgPopup;
		}
		 

}
