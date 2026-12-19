
package com.bank;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankAccountTest {

    // TC01: Successful Deposit
    @Test
    public void testDeposit() {
        BankAccount account = new BankAccount(5000);
        account.deposit(1000);

        assertEquals(6000.0, account.checkBalance(), 0.001);
    }

    // TC02: Successful Withdrawal
    @Test
    public void testWithdraw() {
        BankAccount account = new BankAccount(5000);
        account.withdraw(2000);

        assertEquals(3000.0, account.checkBalance(), 0.001);
    }

    // TC03: Check Balance
    @Test
    public void testCheckBalance() {
        BankAccount account = new BankAccount(2500);

        assertEquals(2500.0, account.checkBalance(), 0.001);
    }

    // TC04: Negative Deposit
    @Test
    public void testNegativeDeposit() {
        BankAccount account = new BankAccount(5000);

        assertThrows(IllegalArgumentException.class,
                () -> account.deposit(-500));
    }

    // TC05: Zero Deposit
    @Test
    public void testZeroDeposit() {
        BankAccount account = new BankAccount(5000);

        assertThrows(IllegalArgumentException.class,
                () -> account.deposit(0));
    }

    // TC06: Negative Withdrawal
    @Test
    public void testNegativeWithdrawal() {
        BankAccount account = new BankAccount(5000);

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(-200));
    }

    // TC07: Zero Withdrawal
    @Test
    public void testZeroWithdrawal() {
        BankAccount account = new BankAccount(5000);

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(0));
    }

    // TC08: Insufficient Balance
    @Test
    public void testInsufficientBalance() {
        BankAccount account = new BankAccount(1000);

        assertThrows(IllegalStateException.class,
                () -> account.withdraw(1500));
    }

    // TC09: Negative Initial Balance
    @Test
    public void testNegativeInitialBalance() {

        assertThrows(IllegalArgumentException.class,
                () -> new BankAccount(-1000));
    }
}
