package com.todomvc.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchURL_Test {
	

public static void main(String[] args) throws InterruptedException {
		

	//System.setProperty("webdriver.chrome.driver", "C:\\Program Files\\Drivers\\chromedriver.exe");
	WebDriver driver= new ChromeDriver();
	driver.get("https://todomvc.com/examples/angular/dist/browser/#/all");
	driver.manage().window().maximize();
	WebElement el1 = driver.findElement(By.cssSelector("input[placeholder='What needs to be done?']"));
	el1.sendKeys("Test");
	//el1.click();
	//el1.submit();
	el1.sendKeys(Keys.ENTER);
	
	Thread.sleep(3000);
	
	//WebElement el2 = driver.findElement(By.cssSelector("input[class='toggle']"));
	//el2.submit();
	//el2.click();
	//el2.sendKeys(Keys.ENTER);
	
	
	//el1.click();
	//el1.enter();
	
	Thread.sleep(3000);
	driver.quit();
	
		
	}
	

}
