package com.qa.opencart.factory;

import java.io.FileInputStream;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.qa.opencart.exceptions.BrowserException;

public class DriverFactory {

	protected WebDriver driver;
	protected Properties prop;
	// Properties prop = new Properties();

	public WebDriver initDriver(Properties prop) {

		String browsername = prop.getProperty("browser");
		System.out.println("browsername : " + browsername);

		switch (browsername) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "safari":
			driver = new SafariDriver();
			break;
		default:
			System.out.println("plz pass the valid browsername : " + browsername);
			throw new BrowserException("=====INVALID BROWSER====");

		}
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		return driver;
	}

	/*
	 * public Properties initProp() { Properties prop = new Properties();
	 * 
	 * try (InputStream is = getClass().getClassLoader()
	 * .getResourceAsStream("config/config.properties")) {
	 * 
	 * if (is == null) { throw new
	 * FileNotFoundException("config.properties not found"); }
	 * 
	 * prop.load(is); } catch (IOException e) { e.printStackTrace(); }
	 * 
	 * return prop; }
	 */

	
	  public Properties initProp() {
	  
	  Properties prop = new Properties(); 
	  try { 
		  FileInputStream ip = new
	  FileInputStream("./src/test/resources/config/config.properties");
	  prop.load(ip);
	  
	  } 
	  catch(FileNotFoundException e) 
	  { e.printStackTrace(); 
	  } catch(IOException e) 
	  { e.printStackTrace(); 
	  }
	  
	  
	  return prop; }
	 
}