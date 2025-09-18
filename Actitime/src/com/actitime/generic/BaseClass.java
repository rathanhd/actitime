package com.actitime.generic;

import java.time.Duration;

import org.apache.xml.security.stax.impl.processor.input.LogInputProcessor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.actitime.pom.HomePage;
import com.actitime.pom.LoginPage;

public class BaseClass {
	public FileLib f=new FileLib();
	public static WebDriver driver;
	@BeforeTest
	public void OpenBrowser()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("http://localhost/login.do");
		
	}
	
	@BeforeMethod
	public void Login()
	{
		LoginPage l = new LoginPage(driver);
		l.setLogin("admin","manager");
		
		
	}
	
	@AfterMethod
	public void Logout()
	{
		HomePage h = new HomePage(driver);
		h.setLogout();
		
	}
	@AfterTest
	public void close()
	{
		driver.quit();
	}
}
