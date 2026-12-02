package com.banking.model;
import java.util.ArrayList;
import java.util.List;
public class Customer {
   private String customerId;
   private String firstName;
   private String surname;
   private String address;
   private List<Account> accounts;
   public Customer(String customerId, String firstName,
                   String surname, String address) {
       this.customerId = customerId;
       this.firstName = firstName;
       this.surname = surname;
       this.address = address;
       this.accounts = new ArrayList<>();
   }
   public void addAccount(Account account) {
       if (account != null && !accounts.contains(account)) {
           accounts.add(account);
       }
   }
   public List<Account> getAccounts() {
       return accounts;
   }
   public String getFullName() {
       return firstName + " " + surname;
   }
   public String getCustomerId() {
       return customerId;
   }
   public String getAddress() {
       return address;
   }
}