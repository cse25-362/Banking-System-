package com.banking.model;
public abstract class Account {
   protected String accountNumber;
   protected double balance;
   protected String branch;
   protected Customer customer;
   public Account(String accountNumber, double balance,
                  String branch, Customer customer) {
       if (customer == null) {
           throw new IllegalArgumentException(
               "An account must belong to a customer.");
       }
       if (balance < 0) {
           throw new IllegalArgumentException(
               "Balance cannot be negative.");
       }
       this.accountNumber = accountNumber;
       this.balance = balance;
       this.branch = branch;
       this.customer = customer;
       customer.addAccount(this);
   }
   public void deposit(double amount) {
       if (amount <= 0) {
           throw new IllegalArgumentException(
               "Deposit must be greater than zero.");
       }
       balance += amount;
   }
   public abstract void withdraw(double amount);
   public double getBalance() {
       return balance;
   }
   public String getAccountNumber() {
       return accountNumber;
   }
   public String getBranch() {
       return branch;
   }
   public Customer getCustomer() {
       return customer;
   }
}


