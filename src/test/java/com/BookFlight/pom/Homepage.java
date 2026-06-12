package com.BookFlight.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class Homepage {
	
            WebDriver driver;	
   //construter         
            public Homepage(WebDriver driver)
            {
            	this.driver=driver;
            }
   //web elements
            By close = By.xpath("//span[@class='commonModal__close']");
            By roundtripButton = By.xpath("//li[@data-cy='roundTrip']");
            By sourceCity = By.id("fromCity");
            By sourceSearchBox = By.xpath("//input[@aria-controls='react-autowhatever-1']");
            By destinationCity = By.id("toCity");
            By destinationSearchBox = By.xpath("//input[@aria-controls='react-autowhatever-1']");
            By searchButton = By.xpath("//a[@class='primaryBtn font24 latoBold widgetSearchBtn ']");
          
   //Action Methods
            
            public void closepopup() throws InterruptedException
            {
            	Thread.sleep(15000);
            	driver.findElement(close).click();
            	Thread.sleep(5000);
            }
            
            public void clickRoundTripButton() throws InterruptedException {
            	driver.findElement(roundtripButton).click();
            	Thread.sleep(2000);
            }
            
            public void enterSourceCity(String fromCity) throws InterruptedException {
            	
            	driver.findElement(sourceCity).click();
            	Thread.sleep(2000);
            	driver.findElement(sourceSearchBox).sendKeys(fromCity);
            	Thread.sleep(2000);
            	driver.findElement(By.xpath("//span[contains(text(),'" + fromCity + "')]")).click();
            }
            
            
            public void enterDestinationCity(String toCity) throws InterruptedException {
            	
            	driver.findElement(destinationCity).click();
            	Thread.sleep(2000);
            	driver.findElement(destinationSearchBox).sendKeys(toCity);
            	Thread.sleep(2000);
            	driver.findElement(By.xpath(" //span[contains(text(),'" + toCity + "')]")).click();
            	Thread.sleep(4000);
            }
            
            public void selectDepartureDate() throws InterruptedException {
            	JavascriptExecutor js= (JavascriptExecutor) driver;
          	js.executeScript("window.scrollBy(300, 360)", "");
        	Thread.sleep(4000);
           	driver.findElement(By.xpath("//div[@aria-label='Fri Jun 12 2026']")).click();
           	Thread.sleep(2000);
            	
            }
            
            public void selectreturnDate() throws InterruptedException {
           	Thread.sleep(2000);
         	driver.findElement(By.xpath("//div[@aria-label='Sat Jun 13 2026']")).click();
        	Thread.sleep(2000);
            }
            
            public void clicksearchButton() throws InterruptedException
            {
//            	JavascriptExecutor js= (JavascriptExecutor) driver;
//           	js.executeScript("window.scrollBy(650, 810)", "");
            	Thread.sleep(2000);
            	driver.findElement(searchButton).click();
            	Thread.sleep(20000);
            }
            
            
}
