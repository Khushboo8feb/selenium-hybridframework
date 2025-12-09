package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.NoSuchElementException;
import java.util.Properties;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import org.apache.commons.io.*;


public class TestBase {
	public WebDriver driver;
	public Properties OR;
	public File f1;
	public FileInputStream file;
	
	public static ExtentReports extent;
	public static ExtentTest test;
	
	
	static {
		Calendar calendar = Calendar.getInstance();
		SimpleDateFormat formatter = new SimpleDateFormat("dd_mm_yyyy_hh_mm_ss");
	}
	

	public void getBrowser(String browser) {
		if (System.getProperty("os.name").contains("Window")) {
			if (browser.equalsIgnoreCase("firefox")) {
				System.out.println(System.getProperty("os.name"));
				driver = new FirefoxDriver();

			} else if (browser.equalsIgnoreCase("chrome")) {
				System.out.println(System.getProperty("os.name"));
				driver = new ChromeDriver();

			}

		} else if (System.getProperty("os.name").contains("Mac")) {
			if (browser.equalsIgnoreCase("firefox")) {

				driver = new FirefoxDriver();

			} else if (browser.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();

			}
		}
	}
	
	public void loadPropertiesFile() throws IOException {
	  OR = new Properties();
	  f1 = new File(System.getProperty("user.dir")+"\\src\\main\\java\\config\\config.properties");
	  file = new FileInputStream(f1);
	  OR.load(file);
	  
	  f1 = new File(System.getProperty("user.dir")+"\\src\\main\\java\\config\\or.properties");
	  file = new FileInputStream(f1);
	  OR.load(file);
	 
	}
	public void getScreenShot(String imageName) throws IOException
	{
		if(imageName.equals("")) {
			imageName = "blank_";
			
		}
		File image =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String imagelocation = System.getProperty("user.dir")+"\\src\\main\\java\\screenshot\\";
		Calendar calendar = Calendar.getInstance();
		SimpleDateFormat dateformatter = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss");
		String actualImageName = imagelocation+imageName+"_"+dateformatter.format(calendar.getTime())+".png";
		File destFle = new File(actualImageName);
		FileUtils.copyFile(image, destFle);
	
	}
	
	public WebElement waitforElement(WebDriver driver, Duration time, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public WebElement waitforElementWithPollingInterval(WebDriver driver, Duration time, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		wait.withTimeout(Duration.ofSeconds(30));
		wait.pollingEvery(Duration.ofSeconds(5));
		wait.ignoring(NoSuchElementException.class);
		return wait.until(ExpectedConditions.elementToBeClickable(element));
			
	}
	public void implicitWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	public void getPropertiesData() {
		
	}
	public static void main(String args[]) throws IOException {
		TestBase test = new TestBase();
		test.getBrowser("chrome");
		test.loadPropertiesFile();
		System.out.println(test.OR.getProperty("url"));
		System.out.println(test.OR.getProperty("username"));
		System.out.println(test.OR.getProperty("password"));
		
	}

}
