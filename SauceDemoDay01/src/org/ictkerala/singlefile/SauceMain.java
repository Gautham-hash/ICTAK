package org.ictkerala.singlefile;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
public class SauceMain {

	public static void main(String[] args) {
		String log_expres="Epic sadface: Password is required";
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--start-maximized");
		
		WebDriver driver=new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
		//driver.get("https://chromewebstore.google.com/?hl=en");
		WebElement uname=driver.findElement(By.id("user-name"));
		uname.sendKeys("Sample");
		WebElement login=driver.findElement(By.id("login-button"));
		login.click();
		WebElement error=driver.findElement(By.tagName("h3"));
		String text=error.getText();
		System.out.println(text);
		if(log_expres.equals(text)) {
			System.out.println("Passed");
		}
			else {
				System.out.println("Failed");
			}
			
		}
		

	}


