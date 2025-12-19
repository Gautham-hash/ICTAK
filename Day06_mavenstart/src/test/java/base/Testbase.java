package base;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;


public class Testbase {
	

	protected WebDriver driver;
	Properties prop;
	
	
	
	public void readProp() throws IOException {
		FileReader fobj=new FileReader("D:\\SDET\\Selenium\\Day06_mavenstart\\src\\test\\resources\\config.properties");
		prop=new Properties();
		prop.load(fobj);
	}
	
	@BeforeTest
	public void browser() throws IOException {
		readProp();
		if (prop.getProperty("browser").equals("firefox")){
			driver=new FirefoxDriver();
		}
		else if(prop.getProperty("browser").equals("edge")) {
			driver=new EdgeDriver();
		}
			else {
				driver=new ChromeDriver();
			}
		
		driver.get(prop.getProperty("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
	}

}
