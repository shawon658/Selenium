package com.test;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Categories {
	WebDriver driver;
	
	Categories(WebDriver driver) {
		this.driver = driver;
		driver.get("https://www.target.com/");
		
	}
	// Verify categories is working as expected.
	
	public void menSection() throws InterruptedException {
		Assert.assertTrue(driver.getCurrentUrl().equals("https://www.target.com/"));
	// Click on the categories.
		String categoriesXpath = "//span[contains(text(),'Categories')]";
		driver.findElement(By.xpath(categoriesXpath)).click();
	// Click on the men section.
		Thread.sleep(2000L);
		String men = "//body/div[3]/div[1]/div[1]/ul[1]/li[7]/a[1]/div[1]";
		driver.findElement(By.xpath(men)).click();
	// click on the Men's Clothing.
		Thread.sleep(2000L);
		String mensClothingXpath = "//body/div[3]/div[1]/div[1]/ul[1]/li[3]/ul[1]/li[1]/a[1]/div[1]";
		driver.findElement(By.xpath(mensClothingXpath)).click();
	// Click on Graphic Tees.
		Thread.sleep(2000L);
		String GraphicTeesXpath = "//body/div[3]/div[1]/div[1]/ul[1]/li[3]/ul[1]/li[1]/a[1]/div[1]";
		driver.findElement(By.xpath(GraphicTeesXpath)).click();
	// Verify Graphic Tees by titile.
		Thread.sleep(2000L);
		String title = "Men's Graphic T-Shirts : Target";
		Assert.assertTrue(driver.getTitle().equals(title));
	}
}
