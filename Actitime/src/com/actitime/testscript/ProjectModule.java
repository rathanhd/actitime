package com.actitime.testscript;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.actitime.generic.BaseClass;
import com.actitime.pom.HomePage;
import com.actitime.pom.ProjectTaskList;

@Listeners(com.actitime.generic.ListenerImplementation.class)
public class ProjectModule extends BaseClass
{
	@Test
	public void createProject()
	{
		HomePage h = new HomePage(driver);
		h.setTasks();
		ProjectTaskList p = new ProjectTaskList(driver);
		p.getAddNewBtn().click();
		p.getCreateProject().click();
		p.getProjectnameTbx().sendKeys("Mission");
		p.getProjectDropdown().click();
		p.getSelectCustomer();
		p.getProjectDescTbx().sendKeys("impossible");
		p.getCreateProjectLink();
		
		
	}
	
	
	
	
}
