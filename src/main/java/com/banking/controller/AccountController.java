package com.banking.controller;
import com.banking.model.*;
import com.banking.view.AccountView;
public class AccountController {
   private AccountView accountView;
   public AccountController(AccountView accountView) {
       this.accountView = accountView;
       accountView.getCreateAccountButton().setOnAction(
           event -> createAccount()
       );
       accountView.getDepositButton().setOnAction(
           event -> deposit()
       );
   }
   private void createAccount() {
       String customerId =
           accountView.getCustomerIdField().getText();
       String accountNumber =
           accountView.getAccountNumberField().getText();
       String accountType =
           accountView.getAccountTypeBox().getValue();
       String amountText =
           accountView.getAmountField().getText();
       try {
           if (customerId.isBlank()
                   || accountNumber.isBlank()
                   || accountType == null
                   || amountText.isBlank()) {
               throw new IllegalArgumentException(
                   "Please complete all fields."
               );
           }
           Customer customer =
               CustomerController.getCustomerById(customerId);
           if (customer == null) {
               throw new IllegalArgumentException(
                   "Customer not found. Register first."
               );
           }
           double amount = Double.parseDouble(amountText);
           Account account;
           switch (accountType) {
               case "Savings Account":
                   account = new SavingsAccount(
                       accountNumber, amount, "Gaborone", customer
                   );
                   break;
               case "Investment Account":
                   account = new InvestmentAccount(
                       accountNumber, amount, "Gaborone", customer
                   );
                   break;
               case "Cheque Account":
                   accountView.getMessageLabel().setText(
                       "Cheque account requires employment and company details."
                   );
                   return;
               default:
                   throw new IllegalArgumentException(
                       "Invalid account type."
                   );
           }
           accountView.getMessageLabel().setText(
               "Account created successfully!"
           );
       } catch (NumberFormatException e) {
           accountView.getMessageLabel().setText(
               "Please enter a valid amount."
           );
       } catch (IllegalArgumentException e) {
           accountView.getMessageLabel().setText(
               e.getMessage()
           );
       }
   }
   private void deposit() {
       try {
           String customerId =
               accountView.getCustomerIdField().getText();
           String accountNumber =
               accountView.getAccountNumberField().getText();
           double amount = Double.parseDouble(
               accountView.getAmountField().getText()
           );
           Customer customer =
               CustomerController.getCustomerById(customerId);
           if (customer == null) {
               throw new IllegalArgumentException(
                   "Customer not found."
               );
           }
           for (Account account : customer.getAccounts()) {
               if (account.getAccountNumber().equals(accountNumber)) {
                   account.deposit(amount);
                   accountView.getMessageLabel().setText(
                       "Deposit successful. New balance: BWP "
                       + account.getBalance()
                   );
                   return;
               }
           }
           accountView.getMessageLabel().setText(
               "Account not found."
           );
       } catch (NumberFormatException e) {
           accountView.getMessageLabel().setText(
               "Please enter a valid amount."
           );
       } catch (IllegalArgumentException e) {
           accountView.getMessageLabel().setText(
               e.getMessage()
           );
       }
   }
}