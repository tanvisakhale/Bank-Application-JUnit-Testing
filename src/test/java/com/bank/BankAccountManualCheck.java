
package com.bank;

public class BankAccountManualCheck {

    public static void main(String[] args) {

        // TC01: Successful Deposit
        BankAccount account1 = new BankAccount(5000);
        account1.deposit(1000);
        System.out.println("TC01 Deposit: " + account1.checkBalance());

        // TC02: Successful Withdrawal
        BankAccount account2 = new BankAccount(5000);
        account2.withdraw(2000);
        System.out.println("TC02 Withdrawal: " + account2.checkBalance());

        // TC03: Check Balance
        BankAccount account3 = new BankAccount(2500);
        System.out.println("TC03 Balance: " + account3.checkBalance());

        // TC04: Negative Deposit
        try {
            new BankAccount(5000).deposit(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("TC04 Negative Deposit: " + e.getClass().getSimpleName());
        }

        // TC05: Zero Deposit
        try {
            new BankAccount(5000).deposit(0);
        } catch (IllegalArgumentException e) {
            System.out.println("TC05 Zero Deposit: " + e.getClass().getSimpleName());
        }

        // TC06: Negative Withdrawal
        try {
            new BankAccount(5000).withdraw(-200);
        } catch (IllegalArgumentException e) {
            System.out.println("TC06 Negative Withdrawal: " + e.getClass().getSimpleName());
        }

        // TC07: Zero Withdrawal
        try {
            new BankAccount(5000).withdraw(0);
        } catch (IllegalArgumentException e) {
            System.out.println("TC07 Zero Withdrawal: " + e.getClass().getSimpleName());
        }

        // TC08: Insufficient Balance
        try {
            new BankAccount(1000).withdraw(1500);
        } catch (IllegalStateException e) {
            System.out.println("TC08 Insufficient Balance: " + e.getClass().getSimpleName());
        }

        // TC09: Negative Initial Balance
        try {
            new BankAccount(-1000);
        } catch (IllegalArgumentException e) {
            System.out.println("TC09 Negative Initial Balance: " + e.getClass().getSimpleName());
        }
    }
}
