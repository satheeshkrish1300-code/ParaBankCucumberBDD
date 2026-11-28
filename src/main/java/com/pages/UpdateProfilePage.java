package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UpdateProfilePage {
    private final WebDriver driver;

    @FindBy(id = "customer.address.street")
    private WebElement addressInput;

    @FindBy(id = "customer.address.city")
    private WebElement cityInput;

    @FindBy(id = "customer.phoneNumber")
    private WebElement phoneInput;

    @FindBy(css = "input[value='Update Profile']")
    private WebElement updateProfileButton;

    @FindBy(css = "#updateProfileResult h1.title")
    private WebElement updateResultTitle;

    public UpdateProfilePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String updateContactInfo(String newAddress, String newCity, String newPhone) {
        try {
            Thread.sleep(500);
        } catch (InterruptedException ignored) {}
        SeleniumUtils.type(driver, addressInput, newAddress);
        SeleniumUtils.type(driver, cityInput, newCity);
        SeleniumUtils.type(driver, phoneInput, newPhone);
        SeleniumUtils.click(driver, updateProfileButton);
        String result = SeleniumUtils.getText(driver, updateResultTitle);
        LoggerUtils.info(UpdateProfilePage.class, "Profile update result: " + result);
        return result;
    }

    public String getDisplayedAddress() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException ignored) {}
        SeleniumUtils.waitForVisibility(driver, addressInput);
        return addressInput.getAttribute("value").trim();
    }

    public String getDisplayedCity() {
        SeleniumUtils.waitForVisibility(driver, cityInput);
        return cityInput.getAttribute("value").trim();
    }

    public String getDisplayedPhone() {
        SeleniumUtils.waitForVisibility(driver, phoneInput);
        return phoneInput.getAttribute("value").trim();
    }
}