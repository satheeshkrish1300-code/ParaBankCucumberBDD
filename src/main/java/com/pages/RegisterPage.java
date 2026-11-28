package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
    private final WebDriver driver;

    @FindBy(id = "customer.firstName")
    private WebElement firstNameInput;

    @FindBy(id = "customer.lastName")
    private WebElement lastNameInput;

    @FindBy(id = "customer.address.street")
    private WebElement addressInput;

    @FindBy(id = "customer.address.city")
    private WebElement cityInput;

    @FindBy(id = "customer.address.state")
    private WebElement stateInput;

    @FindBy(id = "customer.address.zipCode")
    private WebElement zipCodeInput;

    @FindBy(id = "customer.phoneNumber")
    private WebElement phoneInput;

    @FindBy(id = "customer.ssn")
    private WebElement ssnInput;

    @FindBy(id = "customer.username")
    private WebElement usernameInput;

    @FindBy(id = "customer.password")
    private WebElement passwordInput;

    @FindBy(id = "repeatedPassword")
    private WebElement confirmPasswordInput;

    @FindBy(css = "input[value='Register']")
    private WebElement registerButton;

    @FindBy(css = "#rightPanel h1.title")
    private WebElement welcomeTitle;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void registerCustomer(String fName, String lName, String addr, String city,
                                 String state, String zip, String phone, String ssn,
                                 String username, String password) {
        SeleniumUtils.type(driver, firstNameInput, fName);
        SeleniumUtils.type(driver, lastNameInput, lName);
        SeleniumUtils.type(driver, addressInput, addr);
        SeleniumUtils.type(driver, cityInput, city);
        SeleniumUtils.type(driver, stateInput, state);
        SeleniumUtils.type(driver, zipCodeInput, zip);
        SeleniumUtils.type(driver, phoneInput, phone);
        SeleniumUtils.type(driver, ssnInput, ssn);
        SeleniumUtils.type(driver, usernameInput, username);
        SeleniumUtils.type(driver, passwordInput, password);
        SeleniumUtils.type(driver, confirmPasswordInput, password);
        SeleniumUtils.click(driver, registerButton);
        LoggerUtils.info(RegisterPage.class, "Submitted registration for username: " + username);
    }

    public String getRegistrationTitle() {
        return SeleniumUtils.getText(driver, welcomeTitle);
    }
}