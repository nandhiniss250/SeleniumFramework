package uiverificationtest;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class WebTableTest {
	
	WebDriver driver;

    @BeforeClass
    public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
        driver.get("https://demoqa.com/webtables");
    }
    
    @Test
    public void tabletest() {
    	List<WebElement> totalrows=driver.findElements(By.xpath("//table//tbody//tr"));
    	int actualrowcount=totalrows.size();
    	List<WebElement> totalcols=driver.findElements(By.xpath("//table//th"));
    	int actualcolcount=totalcols.size();
    	System.out.println("total row count"+actualrowcount);
    	System.out.println("total col count"+actualcolcount);
    	Assert.assertEquals(actualrowcount,3);
    	Assert.assertEquals(actualcolcount,7);
    	
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}




