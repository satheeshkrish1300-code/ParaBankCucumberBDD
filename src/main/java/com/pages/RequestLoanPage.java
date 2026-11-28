package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RequestLoanPage {
    private final WebDriver driver;

    @FindBy(id = "amount")
    private WebElement loanAmountInput;

    @FindBy(id = "downPayment")
    private WebElement downPaymentInput;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(css = "input[value='Apply Now']")
    private WebElement applyNowButton;

    @FindBy(id = "loanStatus")
    private WebElement loanStatusText;

    public RequestLoanPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String applyForLoan(String loanAmount, String downPayment, String fromAccountId) {
        SeleniumUtils.type(driver, loanAmountInput, loanAmount);
        SeleniumUtils.type(driver, downPaymentInput, downPayment);
        SeleniumUtils.selectByVisibleText(driver, fromAccountDropdown, fromAccountId);
        SeleniumUtils.click(driver, applyNowButton);
        String status = SeleniumUtils.getText(driver, loanStatusText);
        LoggerUtils.info(RequestLoanPage.class, "Loan status for $" + loanAmount + ": " + status);
        return status;
    }
}