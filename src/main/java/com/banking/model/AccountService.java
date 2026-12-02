package com.banking.model;
public class AccountService {
   public void displayAccount(Account account) {
       System.out.println("Account Number: "
               + account.getAccountNumber());
       System.out.println("Balance: BWP "
               + account.getBalance());
   }
   public void displayAccount(Account account, String message) {
       System.out.println(message);
       displayAccount(account);
   }
}