package utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	public void selectDragandDropWithValue(WebElement element, String value) {

	    Select object = new Select(element);
	    object.selectByValue(value);
	}
	public void selectDragandDropWithText(WebElement element, String value) {

	    Select object = new Select(element);
	    object.selectByVisibleText(value);
	}
	public void selectjavaScriptExecuter(WebDriver driver,WebElement element) {

		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", element);
		js.executeScript("window.scrollBy(0,350)", "");
	}

}
