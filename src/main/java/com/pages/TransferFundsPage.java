package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TransferFundsPage {
    private final WebDriver driver;

    @FindBy(id = "amount")
    private WebElement amountInput;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(id = "toAccountId")
    private WebElement toAccountDropdown;

    @FindBy(css = "input[value='Transfer']")
    private WebElement transferButton;

    @FindBy(css = "#showResult h1.title")
    private WebElement transferResultTitle;

    public TransferFundsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String transferFunds(String amount, String fromAccountId, String toAccountId) {
        try {
            Thread.sleep(500);
        } catch (InterruptedException ignored) {}
        SeleniumUtils.type(driver, amountInput, amount);
        SeleniumUtils.selectByVisibleText(driver, fromAccountDropdown, fromAccountId);
        SeleniumUtils.selectByVisibleText(driver, toAccountDropdown, toAccountId);
        SeleniumUtils.click(driver, transferButton);
        String result = SeleniumUtils.getText(driver, transferResultTitle);
        LoggerUtils.info(TransferFundsPage.class, "Transferred $" + amount + " from " + fromAccountId + " to " + toAccountId);
        return result;
    }
}