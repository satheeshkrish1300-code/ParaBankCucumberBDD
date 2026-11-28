package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ParaBankHomePage {
    private final WebDriver driver;

    @FindBy(linkText = "Register")
    private WebElement registerLink;

    @FindBy(name = "username")
    private WebElement usernameInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(css = "input[value='Log In']")
    private WebElement loginButton;

    @FindBy(linkText = "Log Out")
    private WebElement logoutLink;

    @FindBy(linkText = "Open New Account")
    private WebElement openNewAccountLink;

    @FindBy(linkText = "Accounts Overview")
    private WebElement accountsOverviewLink;

    @FindBy(linkText = "Transfer Funds")
    private WebElement transferFundsLink;

    @FindBy(linkText = "Bill Pay")
    private WebElement billPayLink;

    @FindBy(linkText = "Find Transactions")
    private WebElement findTransactionsLink;

    @FindBy(linkText = "Update Contact Info")
    private WebElement updateContactInfoLink;

    @FindBy(linkText = "Request Loan")
    private WebElement requestLoanLink;

    @FindBy(css = "#leftPanel p.smallText")
    private WebElement welcomeUserText;

    public ParaBankHomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickRegister() {
        SeleniumUtils.click(driver, registerLink);
    }

    public void login(String username, String password) {
        SeleniumUtils.type(driver, usernameInput, username);
        SeleniumUtils.type(driver, passwordInput, password);
        SeleniumUtils.click(driver, loginButton);
        LoggerUtils.info(ParaBankHomePage.class, "Logged in as: " + username);
    }

    public void logout() {
        SeleniumUtils.click(driver, logoutLink);
        LoggerUtils.info(ParaBankHomePage.class, "Logged out of ParaBank");
    }

    public boolean isUserLoggedIn() {
        try {
            SeleniumUtils.waitForVisibility(driver, logoutLink);
            return logoutLink.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getWelcomeMessage() {
        return SeleniumUtils.getText(driver, welcomeUserText);
    }

    public void goToOpenNewAccount() {
        SeleniumUtils.click(driver, openNewAccountLink);
    }

    public void goToAccountsOverview() {
        SeleniumUtils.click(driver, accountsOverviewLink);
    }

    public void goToTransferFunds() {
        SeleniumUtils.click(driver, transferFundsLink);
    }

    public void goToBillPay() {
        SeleniumUtils.click(driver, billPayLink);
    }

    public void goToFindTransactions() {
        SeleniumUtils.click(driver, findTransactionsLink);
    }

    public void goToUpdateContactInfo() {
        SeleniumUtils.click(driver, updateContactInfoLink);
    }

    public void goToRequestLoan() {
        SeleniumUtils.click(driver, requestLoanLink);
    }
}