package com.test;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignUpPageAndPageObjects {
	
	WebDriver driver;

	SignUpPageAndPageObjects(WebDriver driver) {
		this.driver = driver;
		driver.get("https://www.target.com/");
	}
	
	// Test if user can create an account successfully!
	public void signupPageObjects(String username, String firstname, String lastname, String phone, String password) throws InterruptedException {
		Assert.assertTrue(driver.getCurrentUrl().equals("https://www.target.com/"));
		
	//Clicking on the dropdown icon;
		Thread.sleep(1000L);
		String dropdownXpath = "//body/div[@id='root']/div[@id='viewport']/div[3]/div[2]/nav[1]/a[7]/span[1]/span[1]/div[1]";
		driver.findElement(By.xpath(dropdownXpath)).click();
		
	// Click on the create account sub link
		Thread.sleep(2000L);
		String createAccountXpath = "//body/div[13]/div[1]/div[1]/ul[1]/li[2]/a[1]/div[1]";
		driver.findElement(By.xpath(createAccountXpath)).click();
		
	// verify create account page
		
		Assert.assertTrue(driver.getTitle().equals("Login: Target"));
	
	//Enter values in the required fields:
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@id='firstname']")).sendKeys(firstname);
		driver.findElement(By.xpath("//input[@id='lastname']")).sendKeys(lastname);
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys(phone);
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
		boolean checkBoxIsSelected = driver.findElement(By.xpath("//body/div[@id='__next']/div[2]/div[1]/div[1]/div[1]/div[2]/form[1]/div[8]/label[1]/div[1]")).isSelected();
		
		if(checkBoxIsSelected) {
			driver.findElement(By.xpath("//body/div[@id='__next']/div[2]/div[1]/div[1]/div[1]/div[2]/form[1]/div[8]/label[1]/div[1]")).click();
			driver.findElement(By.xpath("//body/div[@id='__next']/div[2]/div[1]/div[1]/div[1]/div[2]/form[1]/div[8]/label[1]/div[1]")).click();
		}else {
			driver.findElement(By.xpath("//body/div[@id='__next']/div[2]/div[1]/div[1]/div[1]/div[2]/form[1]/div[8]/label[1]/div[1]")).click();
		}
		driver.findElement(By.xpath("//span[contains(text(),'Create account')]")).isDisplayed();
		
	}

	

}
