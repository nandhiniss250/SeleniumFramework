package test;
import java.util.HashMap;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.LoginPage;
import utils.ExcelUtil;
import listeners.TestListener;
@Listeners(TestListener.class)
public class Logintest extends BaseTest {
	
	
	@Test(priority=0)
	
	public void errormsgvalidation() {
		 System.out.println("Current URL: " + driver.getCurrentUrl());

		LoginPage loginpage=new LoginPage(driver);
		String username = ExcelUtil.getCellData("Sheet1", 1, 0);//standard_user
        String password = ExcelUtil.getCellData("Sheet1", 1, 1);
		loginpage.enterusername(username);
		loginpage.enterpassword("worngpwd");
		loginpage.clickloginbtn();
		
		String actualmsg=driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
		String expectedmsg="Epic sadface: Username and password do not match any user in this service";
		Assert.assertEquals(actualmsg, expectedmsg);
		driver.navigate().refresh();
	
	}
	@Test(priority=1)
	public void login() throws InterruptedException {
		// TODO Auto-generated method stub
		 System.out.println("Current URL: " + driver.getCurrentUrl());

		String actualtitle=driver.getTitle();
		String expected_title="Swag Labs";
		Assert.assertEquals(actualtitle, expected_title);
		LoginPage loginpage=new LoginPage(driver);
		String username = ExcelUtil.getCellData("Sheet1", 1, 0);//standard_user
        String password = ExcelUtil.getCellData("Sheet1", 1, 1);
		loginpage.login(username,password);
		String actualurl=driver.getCurrentUrl();
		System.out.println(actualurl);
		String expectedurl="inventory";
		Assert.assertTrue(actualurl.contains(expectedurl));
		Thread.sleep(5000);

	}
	
	@Test(priority=2)
	public void validatedashboard() {
		LoginPage loginpage=new LoginPage(driver);
		loginpage.clickitem1();
	}
	
	

}
