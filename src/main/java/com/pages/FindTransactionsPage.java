package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class FindTransactionsPage {
    private final WebDriver driver;

    @FindBy(id = "accountId")
    private WebElement accountDropdown;

    @FindBy(id = "amount")
    private WebElement amountInput;

    @FindBy(id = "findByAmount")
    private WebElement findByAmountButton;

    @FindBy(id = "fromDate")
    private WebElement fromDateInput;

    @FindBy(id = "toDate")
    private WebElement toDateInput;

    @FindBy(id = "findByDateRange")
    private WebElement findByDateRangeButton;

    @FindBy(css = "#transactionTable tbody tr")
    private List<WebElement> resultRows;

    public FindTransactionsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public int findByAmount(String accountId, String amount) {
        SeleniumUtils.selectByVisibleText(driver, accountDropdown, accountId);
        SeleniumUtils.type(driver, amountInput, amount);
        SeleniumUtils.click(driver, findByAmountButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ignored) {}
        int count = resultRows.size();
        LoggerUtils.info(FindTransactionsPage.class, "Transactions found by amount $" + amount + ": " + count);
        return count;
    }

    public int findByDateRange(String accountId, String fromDate, String toDate) {
        SeleniumUtils.selectByVisibleText(driver, accountDropdown, accountId);
        SeleniumUtils.type(driver, fromDateInput, fromDate);
        SeleniumUtils.type(driver, toDateInput, toDate);
        SeleniumUtils.click(driver, findByDateRangeButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ignored) {}
        int count = resultRows.size();
        LoggerUtils.info(FindTransactionsPage.class, "Transactions found by date range: " + count);
        return count;
    }
}