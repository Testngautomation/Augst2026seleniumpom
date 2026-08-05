package com.qa.opencart.utils;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class ElementUtil {
	WebDriver driver;
	Actions act;
	
	public void doSelectFromDropDownByVisibleText(By locator, String option) {
		WebElement drpdwn = driver.findElement(locator);
		Select select = new Select(drpdwn);
		select.selectByVisibleText(option);
	
}
	public void doSelectFromDropDownByIdex(By Locator, int index) {
	WebElement ele = driver.findElement(Locator);
	Select select = new Select(ele);
	select.selectByIndex(index);
	}
	
	public void doSelectDropDownByValue(By Locator, String Value) {
		WebElement ele = driver.findElement(Locator);
		Select select = new Select(ele);
		select.selectByValue(Value);
	}
	
	public List getDropDownOptions(By Locator) {
		WebElement ele = driver.findElement(Locator);
		Select select = new Select(ele);
		return select.getOptions();
	}
	
	public void deselectAllDropDownOptions(By Locator) {
		WebElement ele = driver.findElement(Locator);
		Select select = new Select(ele);
		select.deselectAll();
	}
	
	public void deselectDropDownOption(By Locator, String visibletext) {
		WebElement ele = driver.findElement(Locator);
		Select select = new Select(ele);
	    select.deselectByVisibleText(visibletext);	
	}
	
	
	//Actions
	public Actions doActionsUtil() {
		Actions act = new Actions(driver);
		return act;
		
	}
	
	public void moveToElement(By Locator) {
		Actions act = doActionsUtil();
		act.moveToElement(driver.findElement(Locator)).perform();
		
	}
	
	public void toDragAndDrop(By srcLocator, By TaretLocator) {
		Actions act = doActionsUtil();
		act.dragAndDrop(driver.findElement(srcLocator), driver.findElement(TaretLocator)).perform();
		
	}
	public void doContextClickOnCurrentLocation() {
		Actions act = doActionsUtil();
		act.contextClick();
	}
	
	public void doContextClickOnWebElement(By Locator) {
		Actions act = doActionsUtil();
		WebElement ele = driver.findElement(Locator);
		act.contextClick(ele);
	}
	
	
	//Window Handles
	
	public String getWindowhandle()
	{
		String windowId = driver.getWindowHandle();
		return windowId;
	}
	
	public Set getWindowHandles()
	{
		Set <String> windowIds = driver.getWindowHandles();
		return windowIds ;
	}
	
	public void switchToWindow(By Locator) {
		String windowId = getWindowhandle();
		driver.switchTo().window(windowId);
	}
	
	//Frame
	public void switchToFrameByIndex(int index) {
		driver.switchTo().frame(index);
	}
	
	public void switchToFrameByNameorID(String name) {
		driver.switchTo().frame(name);
	}
	
	public void switchToFrameByWebElement(By Locator) {
		WebElement ele = driver.findElement(Locator);
		driver.switchTo().frame(ele);
	}
	
	
	//jsalerts 3 types==> Alerts,confirm,prompt
	//Switch to alert
	//Only OK button
	public void doSwitchToAlert() {
	Alert alrt = driver.switchTo().alert();
	alrt.accept();
		
	}
	
	//Confirm
	//Ok and Cancel buttons
	
	public void doSwitchToAlertConfirm() {
		Alert alrt = driver.switchTo().alert();
		String txt = alrt.getText();
		System.out.println("confirm alert msg : "  + txt);
		alrt.accept();
		}
	
	
	//Switch to prompt alert provide data
	//Only one text field will be present
	//OK Cancel button
	
	public void doSwitchToAlertinput(String input) {
		Alert alrt = driver.switchTo().alert();
		alrt.sendKeys(input);		
		alrt.accept();
	}
	
	
	
}
