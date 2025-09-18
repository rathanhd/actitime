package com.actitime.testscript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.actitime.generic.BaseClass;
import com.actitime.pom.HomePage;
import com.actitime.pom.TaskPage;

public class CustomerModule extends BaseClass
{
	@Test
	public void createCustomer() throws EncryptedDocumentException, IOException
	{
		
		String custName = f.readExcelData("createCustomer", 1 , 1);
		String custDesc = f.readExcelData("createCustomer", 1 , 2);
		HomePage h = new HomePage(driver);
		h.setTasks();
		
		TaskPage t =new TaskPage(driver);
		t.getAddNewBtn().click();
		t.getAddNewBtn().click();
		t.getCustNameTbx().click();
		t.getCustDescTbx().sendKeys("rathan");
		t.getCustDropdown().click();
		t.getOurComapnyLink().click();
		t.getCreateCustBtn().click();
		String msg = t.getVerificationMsgPopup().getText();
		Reporter.log(msg,true);
				
	}
}
