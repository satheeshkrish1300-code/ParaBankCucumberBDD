package com.utils;

import com.config.PropertyReader;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SeleniumUtils {

    private static WebDriverWait getWait(WebDriver driver) {
        int explicitWait = Integer.parseInt(PropertyReader.getProperty("explicitWait"));
        return new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
    }

    public static void waitForVisibility(WebDriver driver, WebElement element) {
        getWait(driver).until(ExpectedConditions.visibilityOf(element));
    }

    public static void waitForClickability(WebDriver driver, WebElement element) {
        getWait(driver).until(ExpectedConditions.elementToBeClickable(element));
    }

    public static void click(WebDriver driver, WebElement element) {
        waitForClickability(driver, element);
        element.click();
    }

    public static void type(WebDriver driver, WebElement element, String text) {
        waitForVisibility(driver, element);
        element.clear();
        element.sendKeys(text);
    }

    public static String getText(WebDriver driver, WebElement element) {
        waitForVisibility(driver, element);
        return element.getText().trim();
    }

    public static void selectByVisibleText(WebDriver driver, WebElement dropdownElement, String visibleText) {
        waitForVisibility(driver, dropdownElement);
        Select select = new Select(dropdownElement);
        select.selectByVisibleText(visibleText);
    }

    public static String captureBase64Screenshot(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
    }
}