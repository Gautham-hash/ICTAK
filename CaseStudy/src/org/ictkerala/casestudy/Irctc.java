package org.ictkerala.casestudy;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class Irctc {

	public static void main(String[] args) throws InterruptedException { {
		ChromeOptions options= new ChromeOptions();
		options.addArguments("start-maximized");
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://www.irctctourism.com/");
		String parentWindowHandle = driver.getWindowHandle();
		WebElement Bbttn=driver.findElement(By.cssSelector("div[class='Nav-icons BusTickets']"));
		Bbttn.click();
		Set <String> allWindowHandles = driver.getWindowHandles();
		for (String windowHandle : allWindowHandles) {
	        if (!windowHandle.equals(parentWindowHandle)) {
	            driver.switchTo().window(windowHandle);
	            break;
	        }
		}
		
		 Thread.sleep(3000);
	
		WebElement Depart=driver.findElement(By.id("departFrom"));
		Depart.sendKeys("Kollam");
		WebElement Going=driver.findElement(By.id("goingTo"));
		Going.sendKeys("Trivandrum");
		
	}

}
}
