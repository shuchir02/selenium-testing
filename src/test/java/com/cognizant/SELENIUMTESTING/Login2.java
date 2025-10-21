//package com.cognizant.SELENIUMTESTING;
//
//import org.testng.Assert;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//import org.openqa.selenium.By;
//
//public class Login2 extends BaseClass{
//	@BeforeClass
//	public void open2() {
//		driver.get("https://training-support.net/webelements/login-form");
//	}
//	
//	
//	@Test
//	public void fun() throws InterruptedException {
//		driver.findElement(By.id("username")).sendKeys("admin");
//		driver.findElement(By.id("password")).sendKeys("password01");
//		driver.findElement(By.xpath("//button")).click();
//		Thread.sleep(5);
//		Assert.assertNotEquals(driver.getCurrentUrl(), "https://training-support.net/webelements/login-success");
//	}
//}
