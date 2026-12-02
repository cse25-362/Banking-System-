package com.banking.model;

public class SavingsAccount extends Account

        implements InterestBearing {

    private static final double MONTHLY_INTEREST_RATE = 0.0005;

    public SavingsAccount(String accountNumber, double balance,

                          String branch, Customer customer) {

        super(accountNumber, balance, branch, customer);

    }

    @Override

    public double calculateInterest() {

        return balance * MONTHLY_INTEREST_RATE;

    }

    @Override

    public void applyInterest() {

        balance += calculateInterest();

    }

    @Override

    public void withdraw(double amount) {

        throw new UnsupportedOperationException(

            "Withdrawals are not allowed on Savings Accounts.");

    }

}
