package com.actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.actitime.generic.BaseClass;

public class ProjectTaskList extends BaseClass
{
	@FindBy(xpath="//div[text()='Add New']")
	private WebElement addNewBtn;
	@FindBy(xpath="//div[text()='+ New Project']")
	private WebElement createProject;
	@FindBy(id="projectPopup_projectName Field")
	private WebElement projectnameTbx;
	@FindBy(xpath="//button[text()='--Please Select Customer to Add Project for  --']")
	private WebElement projectDropdown;
	@FindBy(id="ext-gen112")
	private WebElement selectCustomer;
	@FindBy(id="projectPopup_projectDescriptionField")
	private WebElement projectDescTbx;
	@FindBy(linkText="Create Project")
	private WebElement createProjectLink;
	
	public ProjectTaskList(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}

	public WebElement getAddNewBtn() {
		return addNewBtn;
	}

	public WebElement getCreateProject() {
		return createProject;
	}

	public WebElement getProjectnameTbx() {
		return projectnameTbx;
	}

	public WebElement getProjectDropdown() {
		return projectDropdown;
	}

	public WebElement getSelectCustomer() {
		return selectCustomer;
	}

	public WebElement getProjectDescTbx() {
		return projectDescTbx;
	}

	public WebElement getCreateProjectLink() {
		return createProjectLink;
	}
	
}
