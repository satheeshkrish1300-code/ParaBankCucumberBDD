package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class AccountsOverviewPage {
    private final WebDriver driver;

    @FindBy(id = "accountTable")
    private WebElement accountTable;

    @FindBy(css = "#accountTable tbody tr")
    private List<WebElement> accountRows;

    @FindBy(css = "#transactionTable tbody tr")
    private List<WebElement> transactionRows;

    public AccountsOverviewPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public double getAccountBalance(String accountId) {
        SeleniumUtils.waitForVisibility(driver, accountTable);
        for (WebElement row : accountRows) {
            List<WebElement> cols = row.findElements(By.tagName("td"));
            if (cols.size() >= 2 && cols.get(0).getText().trim().equals(accountId)) {
                return parseCurrency(cols.get(1).getText());
            }
        }
        throw new RuntimeException("Account ID not found in Accounts Overview: " + accountId);
    }

    public double getSumOfIndividualAccounts() {
        SeleniumUtils.waitForVisibility(driver, accountTable);
        double sum = 0.0;
        for (WebElement row : accountRows) {
            List<WebElement> cols = row.findElements(By.tagName("td"));
            if (cols.size() >= 2 && !cols.get(0).getText().trim().equalsIgnoreCase("Total")) {
                sum += parseCurrency(cols.get(1).getText());
            }
        }
        sum = Math.round(sum * 100.0) / 100.0;
        LoggerUtils.info(AccountsOverviewPage.class, "Calculated sum of individual accounts: " + sum);
        return sum;
    }

    public double getDisplayedTotalBalance() {
        SeleniumUtils.waitForVisibility(driver, accountTable);
        for (WebElement row : accountRows) {
            List<WebElement> cols = row.findElements(By.tagName("td"));
            if (cols.size() >= 2 && cols.get(0).getText().trim().equalsIgnoreCase("Total")) {
                double total = parseCurrency(cols.get(1).getText());
                LoggerUtils.info(AccountsOverviewPage.class, "Displayed Total balance: " + total);
                return total;
            }
        }
        throw new RuntimeException("Total row not found in Accounts Overview table");
    }

    public int openAccountAndGetUITransactionCount(String accountId) {
        SeleniumUtils.waitForVisibility(driver, accountTable);
        WebElement accountLink = driver.findElement(By.linkText(accountId));
        SeleniumUtils.click(driver, accountLink);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ignored) {}
        int count = transactionRows.size();
        LoggerUtils.info(AccountsOverviewPage.class, "UI transaction count for account " + accountId + ": " + count);
        return count;
    }

    private double parseCurrency(String currencyText) {
        String cleaned = currencyText.replace("$", "").replace(",", "").trim();
        return Double.parseDouble(cleaned);
    }
}