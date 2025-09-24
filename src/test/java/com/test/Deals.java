package com.test;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Deals {
	WebDriver driver;
	
	Deals(WebDriver driver) {
		this.driver = driver;
		driver.get("https://www.target.com/");
	}
	public void verifyDeals() throws InterruptedException {
	
	// Verify target Deals.
		Assert.assertTrue(driver.getCurrentUrl().equals("https://www.target.com/"));
		driver.findElement(By.xpath("//a[@id='secondary']")).click();
		
		Thread.sleep(2000L);
		String clearance = "//div[text()='Clearance']";
		driver.findElement(By.xpath(clearance)).click();
		
		Thread.sleep(2000L);
		//String chooseOption = "//body/div[@id='root']/div[@id='viewport']/div[@id='mainContainer']/div[4]/div[2]/div[1]/div[1]/div[3]/div[2]/ul[1]/li[2]/div[1]/div[2]/div[1]/div[1]/div[5]/div[1]/div[1]/div[1]/button[1]";
		//driver.findElement(By.xpath(chooseOption)).click();
	
		String search = "//input[@id='search']";
		driver.findElement(By.xpath(search)).sendKeys("Cloth");
		
	}

}
