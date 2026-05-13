package utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {
	public static int EXPLICITWAIT=5;
	public void waitUntilElementToBeClickable(WebDriver driver, WebElement element) {

	    WebDriverWait wait = new WebDriverWait(driver,
	        Duration.ofSeconds(EXPLICITWAIT));
	    wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	public void waitUntilalertIsPresent(WebDriver driver, WebElement element) {

	    WebDriverWait wait = new WebDriverWait(driver,
	        Duration.ofSeconds(EXPLICITWAIT));
	    wait.until(ExpectedConditions.alertIsPresent());
	}
	public void waitUntilattributeToBe(WebDriver driver, WebElement element) {

	    WebDriverWait wait = new WebDriverWait(driver,
	        Duration.ofSeconds(EXPLICITWAIT));
	    wait.until(ExpectedConditions.attributeToBe(element, null, null));
	}
	public void waitUntildomAttributeToBe(WebDriver driver, WebElement element) {

	    WebDriverWait wait = new WebDriverWait(driver,
	        Duration.ofSeconds(EXPLICITWAIT));
	    wait.until(ExpectedConditions.domAttributeToBe(element, null, null));
	}
	
	


}
