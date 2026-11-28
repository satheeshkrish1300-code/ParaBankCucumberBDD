package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class OpenAccountPage {
    private final WebDriver driver;

    @FindBy(id = "type")
    private WebElement accountTypeDropdown;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(css = "input[value='Open New Account']")
    private WebElement openNewAccountButton;

    @FindBy(id = "newAccountId")
    private WebElement newAccountIdLink;

    public OpenAccountPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getDefaultExistingAccountId() {
        SeleniumUtils.waitForVisibility(driver, fromAccountDropdown);
        Select select = new Select(fromAccountDropdown);
        return select.getFirstSelectedOption().getText().trim();
    }

    public String openNewAccount(String accountType, String fromAccountId) {
        SeleniumUtils.selectByVisibleText(driver, accountTypeDropdown, accountType);
        SeleniumUtils.selectByVisibleText(driver, fromAccountDropdown, fromAccountId);
        try {
            Thread.sleep(500);
        } catch (InterruptedException ignored) {}
        SeleniumUtils.click(driver, openNewAccountButton);
        String createdAccountId = SeleniumUtils.getText(driver, newAccountIdLink);
        LoggerUtils.info(OpenAccountPage.class, "Opened new " + accountType + " account with ID: " + createdAccountId);
        return createdAccountId;
    }
}