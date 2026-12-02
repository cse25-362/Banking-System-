package com.banking.model;
public class ChequeAccount extends Account {
   private String companyName;
   private String companyAddress;
   public ChequeAccount(String accountNumber, double balance,
                        String branch, Customer customer,
                        boolean employed, String companyName,
                        String companyAddress) {
       super(accountNumber, balance,
             branch, validateCustomer(customer, employed,
             companyName, companyAddress));
       this.companyName = companyName.trim();
       this.companyAddress = companyAddress.trim();
   }
   private static Customer validateCustomer(
           Customer customer,
           boolean employed,
           String companyName,
           String companyAddress) {
       if (!employed) {
           throw new IllegalArgumentException(
               "Cheque accounts are only available to employed customers.");
       }
       if (companyName == null || companyName.isBlank()) {
           throw new IllegalArgumentException(
               "Company name is required.");
       }
       if (companyAddress == null || companyAddress.isBlank()) {
           throw new IllegalArgumentException(
               "Company address is required.");
       }
       return customer;
   }
   @Override
   public void withdraw(double amount) {
       if (amount <= 0) {
           throw new IllegalArgumentException(
               "Withdrawal amount must be greater than zero.");
       }
       if (amount > balance) {
           throw new IllegalArgumentException(
               "Insufficient funds.");
       }
       balance -= amount;
   }
   public String getCompanyName() {
       return companyName;
   }
   public String getCompanyAddress() {
       return companyAddress;
   }
}

