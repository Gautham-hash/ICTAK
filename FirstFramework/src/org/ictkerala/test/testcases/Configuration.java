package org.ictkerala.test.testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Configuration {
	
	WebDriver driver;
	
	
	public void setUp() {
	
		driver.manage().window().maximize();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
		
	}

}
