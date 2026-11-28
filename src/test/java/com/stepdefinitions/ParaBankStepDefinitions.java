package com.stepdefinitions;

import com.config.PropertyReader;
import com.hooks.Hooks;
import com.pages.*;
import com.utils.LoggerUtils;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ParaBankStepDefinitions {

    private final WebDriver driver = Hooks.getDriver();

    private final ParaBankHomePage homePage = new ParaBankHomePage(driver);
    private final RegisterPage registerPage = new RegisterPage(driver);
    private final OpenAccountPage openAccountPage = new OpenAccountPage(driver);
    private final AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
    private final TransferFundsPage transferFundsPage = new TransferFundsPage(driver);
    private final BillPayPage billPayPage = new BillPayPage(driver);
    private final FindTransactionsPage findTransactionsPage = new FindTransactionsPage(driver);
    private final RequestLoanPage requestLoanPage = new RequestLoanPage(driver);
    private final UpdateProfilePage updateProfilePage = new UpdateProfilePage(driver);

    // Shared E2E test state across scenarios
    private static String registeredUsername;
    private static String registeredPassword;
    private static String checkingAccountId;
    private static String savingsAccountId;

    private double initialCheckingBalance;
    private double initialSavingsBalance;
    private String transferResult;
    private String billPayResult;
    private int foundTransactionCount;
    private String loanStatus;
    private String profileUpdateResult;
    private int uiTransactionCount;
    private int apiTransactionCount;

    // --- Flow 1 ---
    @Given("the user launches the ParaBank application")
    public void launchParaBank() {
        driver.get(PropertyReader.getProperty("url"));
    }

    @When("the user registers a new customer with valid profile details")
    public void registerNewCustomer() {
        registeredUsername = PropertyReader.getProperty("usernamePrefix") + (10000 + new Random().nextInt(90000));
        registeredPassword = PropertyReader.getProperty("password");

        homePage.clickRegister();
        registerPage.registerCustomer(
                PropertyReader.getProperty("firstName"),
                PropertyReader.getProperty("lastName"),
                PropertyReader.getProperty("address"),
                PropertyReader.getProperty("city"),
                PropertyReader.getProperty("state"),
                PropertyReader.getProperty("zipCode"),
                PropertyReader.getProperty("phone"),
                PropertyReader.getProperty("ssn"),
                registeredUsername,
                registeredPassword
        );
    }

    @Then("the registration confirmation message should be displayed")
    public void verifyRegistrationMessage() {
        String title = registerPage.getRegistrationTitle();
        Assert.assertTrue(title.contains("Welcome " + registeredUsername),
                "Expected Welcome title with username, got: " + title);
    }

    @And("the user should be automatically logged into the account")
    public void verifyAutoLogin() {
        Assert.assertTrue(homePage.isUserLoggedIn(), "User should be logged in automatically after registration");
    }

    // --- Flow 2 ---
    @Given("the user navigates to the Open New Account page")
    public void navigateToOpenNewAccount() {
        homePage.goToOpenNewAccount();
    }

    @When("the user captures the default Checking account ID and opens a new {string} account")
    public void captureCheckingAndOpenSavings(String accountType) {
        checkingAccountId = openAccountPage.getDefaultExistingAccountId();
        Assert.assertFalse(checkingAccountId.isEmpty(), "Default Checking Account ID should not be empty");
        savingsAccountId = openAccountPage.openNewAccount(accountType, checkingAccountId);
        LoggerUtils.info(ParaBankStepDefinitions.class,
                "Checking ID: " + checkingAccountId + " | Savings ID: " + savingsAccountId);
    }

    @Then("a new Savings account ID should be generated")
    public void verifyNewSavingsId() {
        Assert.assertFalse(savingsAccountId.isEmpty(), "New Savings Account ID should be generated");
        Assert.assertNotEquals(savingsAccountId, checkingAccountId, "Savings ID must differ from Checking ID");
    }

    // --- Flow 3 ---
    @Given("the user checks initial balances on the Accounts Overview page")
    public void checkInitialBalances() {
        homePage.goToAccountsOverview();
        initialCheckingBalance = accountsOverviewPage.getAccountBalance(checkingAccountId);
        initialSavingsBalance = accountsOverviewPage.getAccountBalance(savingsAccountId);
    }

    @When("the user transfers funds from Checking to Savings account")
    public void transferFunds() {
        String amount = PropertyReader.getProperty("transferAmount");
        homePage.goToTransferFunds();
        transferResult = transferFundsPage.transferFunds(amount, checkingAccountId, savingsAccountId);
    }

    @Then("the transfer confirmation message should be displayed")
    public void verifyTransferMessage() {
        Assert.assertEquals(transferResult, "Transfer Complete!", "Transfer confirmation mismatch");
    }

    @And("both Checking and Savings balances should reflect the exact transfer amount")
    public void verifyUpdatedBalances() {
        double amount = Double.parseDouble(PropertyReader.getProperty("transferAmount"));
        homePage.goToAccountsOverview();
        double updatedChecking = accountsOverviewPage.getAccountBalance(checkingAccountId);
        double updatedSavings = accountsOverviewPage.getAccountBalance(savingsAccountId);

        Assert.assertEquals(updatedChecking, Math.round((initialCheckingBalance - amount) * 100.0) / 100.0,
                "Checking balance did not decrease accurately");
        Assert.assertEquals(updatedSavings, Math.round((initialSavingsBalance + amount) * 100.0) / 100.0,
                "Savings balance did not increase accurately");
    }

    // --- Flow 4 ---
    @Given("the user navigates to the Bill Pay page")
    public void navigateToBillPay() {
        homePage.goToBillPay();
    }

    @When("the user submits an external bill payment from the Checking account")
    public void submitBillPayment() {
        billPayResult = billPayPage.payBill(
                PropertyReader.getProperty("payeeName"),
                PropertyReader.getProperty("payeeAddress"),
                PropertyReader.getProperty("payeeCity"),
                PropertyReader.getProperty("payeeState"),
                PropertyReader.getProperty("payeeZipCode"),
                PropertyReader.getProperty("payeePhone"),
                PropertyReader.getProperty("payeeAccount"),
                PropertyReader.getProperty("billAmount"),
                checkingAccountId
        );
    }

    @Then("the bill payment confirmation message should be displayed")
    public void verifyBillPayConfirmation() {
        Assert.assertEquals(billPayResult, "Bill Payment Complete", "Bill payment confirmation mismatch");
    }

    // --- Flow 5 ---
    @Given("the user navigates to the Find Transactions page")
    public void navigateToFindTransactions() {
        homePage.goToFindTransactions();
    }

    @When("the user searches transactions on the Checking account by the bill payment amount")
    public void searchByAmount() {
        foundTransactionCount = findTransactionsPage.findByAmount(
                checkingAccountId, PropertyReader.getProperty("billAmount"));
    }

    @Then("at least one matching transaction entry should be displayed")
    public void verifyTransactionByAmount() {
        Assert.assertTrue(foundTransactionCount >= 1, "Expected at least 1 transaction matching bill amount");
    }

    @When("the user searches transactions on the Checking account for today's date range")
    public void searchByDateRange() {
        homePage.goToFindTransactions();
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("MM-dd-yyyy"));
        foundTransactionCount = findTransactionsPage.findByDateRange(checkingAccountId, today, today);
    }

    @Then("transaction entries for the date range should be displayed")
    public void verifyTransactionByDateRange() {
        Assert.assertTrue(foundTransactionCount >= 1, "Expected transactions within today's date range");
    }

    // --- Flow 6 & 7 ---
    @Given("the user navigates to the Request Loan page")
    public void navigateToRequestLoan() {
        homePage.goToRequestLoan();
    }

    @When("the user applies for an eligible loan amount with sufficient down payment")
    public void applyApprovedLoan() {
        loanStatus = requestLoanPage.applyForLoan(
                PropertyReader.getProperty("approvedLoanAmount"),
                PropertyReader.getProperty("approvedDownPayment"),
                checkingAccountId
        );
    }

    @When("the user applies for an excessive loan amount exceeding available funds")
    public void applyDeniedLoan() {
        loanStatus = requestLoanPage.applyForLoan(
                PropertyReader.getProperty("deniedLoanAmount"),
                PropertyReader.getProperty("deniedDownPayment"),
                checkingAccountId
        );
    }

    @Then("the loan application status should be {string}")
    public void verifyLoanStatus(String expectedStatus) {
        Assert.assertEquals(loanStatus, expectedStatus, "Loan application status mismatch");
    }

    // --- Flow 8 ---
    @Given("the user navigates to the Update Contact Info page")
    public void navigateToUpdateContactInfo() {
        homePage.goToUpdateContactInfo();
    }

    @When("the user updates address, city, and phone number")
    public void updateContactInfo() {
        profileUpdateResult = updateProfilePage.updateContactInfo(
                PropertyReader.getProperty("updatedAddress"),
                PropertyReader.getProperty("updatedCity"),
                PropertyReader.getProperty("updatedPhone")
        );
    }

    @Then("the profile update confirmation message should be displayed")
    public void verifyProfileUpdatedMessage() {
        Assert.assertEquals(profileUpdateResult, "Profile Updated", "Profile update confirmation mismatch");
    }

    @When("the user logs out and logs back in with the registered credentials")
    public void logoutAndRelogin() {
        homePage.logout();
        homePage.login(registeredUsername, registeredPassword);
        homePage.goToUpdateContactInfo();
    }

    @Then("the updated address, city, and phone number should persist on the profile page")
    public void verifyProfilePersistence() {
        Assert.assertEquals(updateProfilePage.getDisplayedAddress(), PropertyReader.getProperty("updatedAddress"));
        Assert.assertEquals(updateProfilePage.getDisplayedCity(), PropertyReader.getProperty("updatedCity"));
        Assert.assertEquals(updateProfilePage.getDisplayedPhone(), PropertyReader.getProperty("updatedPhone"));
    }

    // --- Flow 9 ---
    @Given("the user navigates to the Accounts Overview page")
    public void navigateToAccountsOverview() {
        homePage.goToAccountsOverview();
    }

    @Then("the displayed Total balance should equal the exact sum of all individual accounts")
    public void verifyTotalEqualsSum() {
        double sum = accountsOverviewPage.getSumOfIndividualAccounts();
        double displayedTotal = accountsOverviewPage.getDisplayedTotalBalance();
        Assert.assertEquals(displayedTotal, sum, "Displayed Total does not match sum of individual accounts");
    }

    // --- Flow 10 ---
    @Given("the user opens the Checking account transaction history on the UI")
    public void openUITransactions() {
        homePage.goToAccountsOverview();
        uiTransactionCount = accountsOverviewPage.openAccountAndGetUITransactionCount(checkingAccountId);
    }

    @When("the user queries the ParaBank REST API for the Checking account transactions")
    public void queryRestApiTransactions() throws Exception {
        String apiUrl = "https://parabank.parasoft.com/parabank/services/bank/accounts/"
                + checkingAccountId + "/transactions";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        Assert.assertEquals(response.statusCode(), 200, "ParaBank REST API did not return HTTP 200");

        String body = response.body();
        Matcher matcher = Pattern.compile("\"id\"\\s*:\\s*\\d+").matcher(body);
        apiTransactionCount = 0;
        while (matcher.find()) {
            apiTransactionCount++;
        }
        LoggerUtils.info(ParaBankStepDefinitions.class,
                "API transaction count for account " + checkingAccountId + ": " + apiTransactionCount);
    }

    @Then("the UI transaction count should match the REST API transaction count")
    public void verifyUIAndApiTransactionCountMatch() {
        Assert.assertEquals(uiTransactionCount, apiTransactionCount,
                "Mismatch between UI transaction count and REST API transaction count");
    }
}