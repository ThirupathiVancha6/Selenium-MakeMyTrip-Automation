package com.BookTicket.testCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;  	
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.BookFlight.pom.Homepage;

public class Testcases {
	//driver
	WebDriver driver;
	
	@BeforeTest
	public void launchchromebrowser()
	{
		driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
				
	}

	
	@Test
	public void searchflighttickets() throws InterruptedException {
		Homepage homepage = new Homepage(driver);
	
		homepage.closepopup();
		homepage.clickRoundTripButton();
		homepage.enterSourceCity("Mumbai");
		homepage.enterDestinationCity("Hyderabad");
		homepage.selectDepartureDate();
		homepage.selectreturnDate();
		homepage.clicksearchButton();
		
	}
	
	@AfterTest
	public void closeBrowser()
	{
	driver.close();
	}
	
}
