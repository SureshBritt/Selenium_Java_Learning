package day24.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
public class CommonActions {
public static void click(WebDriver driver, WebElement element) {
        element.click();
    }
public static void type(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
    }
public static void jsClick(WebDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }
public static void selectByText(WebElement element, String value) {
        new Select(element).selectByVisibleText(value);
    }
}

