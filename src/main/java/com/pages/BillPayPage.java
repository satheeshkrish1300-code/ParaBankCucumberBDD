package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BillPayPage {
    private final WebDriver driver;

    @FindBy(name = "payee.name")
    private WebElement payeeNameInput;

    @FindBy(name = "payee.address.street")
    private WebElement payeeAddressInput;

    @FindBy(name = "payee.address.city")
    private WebElement payeeCityInput;

    @FindBy(name = "payee.address.state")
    private WebElement payeeStateInput;

    @FindBy(name = "payee.address.zipCode")
    private WebElement payeeZipCodeInput;

    @FindBy(name = "payee.phoneNumber")
    private WebElement payeePhoneInput;

    @FindBy(name = "payee.accountNumber")
    private WebElement payeeAccountInput;

    @FindBy(name = "verifyAccount")
    private WebElement verifyAccountInput;

    @FindBy(name = "amount")
    private WebElement amountInput;

    @FindBy(name = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(css = "input[value='Send Payment']")
    private WebElement sendPaymentButton;

    @FindBy(css = "#billpayResult h1.title")
    private WebElement billPayResultTitle;

    public BillPayPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String payBill(String name, String address, String city, String state, String zip,
                          String phone, String payeeAcc, String amount, String fromAccountId) {
        SeleniumUtils.type(driver, payeeNameInput, name);
        SeleniumUtils.type(driver, payeeAddressInput, address);
        SeleniumUtils.type(driver, payeeCityInput, city);
        SeleniumUtils.type(driver, payeeStateInput, state);
        SeleniumUtils.type(driver, payeeZipCodeInput, zip);
        SeleniumUtils.type(driver, payeePhoneInput, phone);
        SeleniumUtils.type(driver, payeeAccountInput, payeeAcc);
        SeleniumUtils.type(driver, verifyAccountInput, payeeAcc);
        SeleniumUtils.type(driver, amountInput, amount);
        SeleniumUtils.selectByVisibleText(driver, fromAccountDropdown, fromAccountId);
        SeleniumUtils.click(driver, sendPaymentButton);
        String result = SeleniumUtils.getText(driver, billPayResultTitle);
        LoggerUtils.info(BillPayPage.class, "Bill payment result: " + result);
        return result;
    }
}