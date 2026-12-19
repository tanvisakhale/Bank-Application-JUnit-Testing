# Bank Application – JUnit 5 Testing

A beginner-friendly Java bank account application built with **Maven** and tested with **JUnit 5**. It demonstrates depositing money, withdrawing money, checking the account balance, and validating invalid transactions with exceptions.

## Features

- Create a bank account with an initial balance
- Deposit money into the account
- Withdraw money from the account
- Check the current account balance
- Reject zero or negative deposit and withdrawal amounts
- Reject a negative initial balance
- Prevent withdrawals that exceed the available balance

## Exception Handling

| Situation | Exception |
|---|---|
| Negative initial balance | `IllegalArgumentException` |
| Zero or negative deposit | `IllegalArgumentException` |
| Zero or negative withdrawal | `IllegalArgumentException` |
| Withdrawal greater than the available balance | `IllegalStateException` |

## Technology Stack

- Java
- Eclipse IDE
- Maven
- JUnit Jupiter 5.11.4

## Project Structure

```text
Bank_Application_Junit_App/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/bank/
│   │           └── BankAccount.java
│   └── test/
│       └── java/
│           └── com/bank/
│               ├── BankAccountTest.java
│               └── BankAccountManualCheck.java
├── pom.xml
└── README.md
```

## How to Run in Eclipse

1. Clone or download this repository.
2. In Eclipse, select **File → Import → Maven → Existing Maven Projects**.
3. Choose the project folder and finish the import.
4. Allow Maven to resolve the dependencies in `pom.xml`.
5. To run the automated tests, right-click `BankAccountTest.java` and select **Run As → JUnit Test**.
6. To run the manual checks, right-click `BankAccountManualCheck.java` and select **Run As → Java Application**.

## Run Tests from a Terminal

From the project root (the folder containing `pom.xml`), run:

```bash
mvn clean test
```

## Manual Test Coverage

The manual check program covers 9 scenarios:

| Test ID | Scenario | Expected outcome |
|---|---|---|
| TC01 | Deposit 1,000 into an account with 5,000 | Balance becomes 6,000 |
| TC02 | Withdraw 2,000 from an account with 5,000 | Balance becomes 3,000 |
| TC03 | Check an account with an initial balance of 2,500 | Balance is 2,500 |
| TC04 | Deposit a negative amount | `IllegalArgumentException` |
| TC05 | Deposit zero | `IllegalArgumentException` |
| TC06 | Withdraw a negative amount | `IllegalArgumentException` |
| TC07 | Withdraw zero | `IllegalArgumentException` |
| TC08 | Withdraw 1,500 from an account with 1,000 | `IllegalStateException` |
| TC09 | Create an account with a negative initial balance | `IllegalArgumentException` |

## Automated JUnit Tests

`BankAccountTest.java` contains **9 JUnit 5 test methods** covering successful operations and invalid inputs.

**Verified result during development:** 9 tests run, 0 failures, 0 errors.

## Repository

https://github.com/tanvisakhale/Bank-Application-JUnit-Testing

## Learning Purpose

This project was created for practicing Java classes and objects, constructors, encapsulation, validation, exception handling, manual test cases, Maven project structure, and JUnit 5 assertions.

> **Educational project:** This is a basic in-memory bank account exercise. It is not connected to a real bank, does not persist account data, and is not designed for real financial transactions. For real financial calculations, `BigDecimal` is generally preferable to `double`.
