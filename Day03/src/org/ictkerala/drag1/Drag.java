package org.ictkerala.drag1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Drag {
	public static void main(String[] args) {
		ChromeOptions options= new ChromeOptions();
		options.addArguments("--start-maximized");
		options.addArguments("--disable-notifications");
		WebDriver driver=new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://demoqa.com/droppable");
		WebElement Drag=driver.findElement(By.id("draggable"));
		WebElement Drop=driver.findElement(By.id("droppable"));
		Actions obj=new Actions(driver);
//		obj.dragAndDrop(Drag, Drop).perform();
		obj.clickAndHold(Drag).moveToElement(Drop).release().perform();
		String text=Drop.getText();
		
		System.out.println(text);
		
		
		
		
	}

}


}
