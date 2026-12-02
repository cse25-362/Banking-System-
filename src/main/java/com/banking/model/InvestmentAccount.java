package com.banking.model;
public class InvestmentAccount extends Account
       implements InterestBearing {
   private static final double MONTHLY_INTEREST_RATE = 0.05;
   private static final double MINIMUM_OPENING_DEPOSIT = 500.00;
   public InvestmentAccount(String accountNumber,
                            double initialDeposit,
                            String branch,
                            Customer customer) {
       super(accountNumber,
             validateOpeningDeposit(initialDeposit),
             branch,
             customer);
   }
   private static double validateOpeningDeposit(double amount) {
       if (amount < MINIMUM_OPENING_DEPOSIT) {
           throw new IllegalArgumentException(
               "Minimum opening deposit is BWP500.");
       }
       return amount;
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
       if (amount <= 0) {
           throw new IllegalArgumentException(
               "Withdrawal must be greater than zero.");
       }
       if (amount > balance) {
           throw new IllegalArgumentException(
               "Insufficient funds.");
       }
       balance -= amount;
   }
}