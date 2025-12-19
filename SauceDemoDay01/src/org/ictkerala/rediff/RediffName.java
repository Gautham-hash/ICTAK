package org.ictkerala.rediff;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RediffName {

	public static void main(String[] args) {
		ChromeOptions options= new ChromeOptions();
		options.addArguments("start-maximized");
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		//WebElement name=driver.findElement(By.cssSelector("input[placeholder='Enter your full name']"));
		WebElement name=driver.findElement(By.cssSelector("input[name^='name']"));
		name.sendKeys("Gautham");
//		WebElement date=driver.findElement(By.className("day"));
//		date.click();
//		Select obj=new Select(date);
//		obj.selectByIndex(11);
		Select newobj= new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Day')]")));
		newobj.selectByVisibleText("11");
		

	}

}
