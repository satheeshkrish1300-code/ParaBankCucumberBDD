Feature: ParaBank End-to-End Online Banking Workflows

  @E2E @Flow1
  Scenario: 01 Register a new banking customer and verify auto-login
    Given the user launches the ParaBank application
    When the user registers a new customer with valid profile details
    Then the registration confirmation message should be displayed
    And the user should be automatically logged into the account

  @E2E @Flow2
  Scenario: 02 Open a new Savings account and capture the generated Account ID
    Given the user navigates to the Open New Account page
    When the user captures the default Checking account ID and opens a new "SAVINGS" account
    Then a new Savings account ID should be generated

  @E2E @Flow3
  Scenario: 03 Transfer funds between Checking and Savings and verify updated balances
    Given the user checks initial balances on the Accounts Overview page
    When the user transfers funds from Checking to Savings account
    Then the transfer confirmation message should be displayed
    And both Checking and Savings balances should reflect the exact transfer amount

  @E2E @Flow4
  Scenario: 04 Pay an external bill via Bill Pay and verify confirmation
    Given the user navigates to the Bill Pay page
    When the user submits an external bill payment from the Checking account
    Then the bill payment confirmation message should be displayed

  @E2E @Flow5
  Scenario: 05 Find transactions by Amount and Date Range
    Given the user navigates to the Find Transactions page
    When the user searches transactions on the Checking account by the bill payment amount
    Then at least one matching transaction entry should be displayed
    When the user searches transactions on the Checking account for today's date range
    Then transaction entries for the date range should be displayed

  @E2E @Flow6
  Scenario: 06 Request a Loan with sufficient balance and verify Approved status
    Given the user navigates to the Request Loan page
    When the user applies for an eligible loan amount with sufficient down payment
    Then the loan application status should be "Approved"

  @E2E @Flow7
  Scenario: 07 Request a Loan with insufficient funds and verify Denied status
    Given the user navigates to the Request Loan page
    When the user applies for an excessive loan amount exceeding available funds
    Then the loan application status should be "Denied"

  @E2E @Flow8
  Scenario: 08 Update contact information, re-login, and verify persistence
    Given the user navigates to the Update Contact Info page
    When the user updates address, city, and phone number
    Then the profile update confirmation message should be displayed
    When the user logs out and logs back in with the registered credentials
    Then the updated address, city, and phone number should persist on the profile page

  @E2E @Flow9
  Scenario: 09 Verify Accounts Overview total equals the sum of individual accounts
    Given the user navigates to the Accounts Overview page
    Then the displayed Total balance should equal the exact sum of all individual accounts

  @E2E @Flow10
  Scenario: 10 Cross-check UI transaction history against ParaBank REST API
    Given the user opens the Checking account transaction history on the UI
    When the user queries the ParaBank REST API for the Checking account transactions
    Then the UI transaction count should match the REST API transaction count