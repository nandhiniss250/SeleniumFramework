package uiverificationtest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class WebTable_SpecificvalueTest {
	
	WebDriver driver;

    @BeforeClass
    public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
        driver.get("https://demoqa.com/webtables");
    }
    
    @Test
    public void tabletest() {
    	// Locate the complete row containing Alden
    	WebElement row= driver.findElement(By.xpath("//table//tbody//tr[td[text()='Alden']]"));
    	 // Get all cells present in that row
    	List<WebElement> cells=row.findElements(By.tagName("td"));
    	// Get Department (6th column)
    	String dept=cells.get(5).getText();
    	System.out.println(dept);
    	
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}



