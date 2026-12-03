package com.banking.controller;
import com.banking.dao.AccountDAO;
import com.banking.dao.TransactionDAO;
import com.banking.model.*;
import com.banking.view.AccountView;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
public class AccountController {
   private AccountView accountView;
   private AccountDAO accountDAO = new AccountDAO();
   private TransactionDAO transactionDAO = new TransactionDAO();
   public AccountController(AccountView accountView) {
       this.accountView = accountView;
       accountView.getCreateAccountButton().setOnAction(
           event -> createAccount()
       );
       accountView.getDepositButton().setOnAction(
           event -> deposit()
       );
       accountView.getPayInterestButton().setOnAction(
           event-> payInterest()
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
           String dbType;
           switch (accountType) {
               case "Savings Account":
                   account = new SavingsAccount(
                       accountNumber, amount, "Gaborone", customer
                   );
                   dbType = "SAVINGS";
                   break;
               case "Investment Account":
                   account = new InvestmentAccount(
                       accountNumber, amount, "Gaborone", customer
                   );
                   dbType = "INVESTMENT";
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
           BigDecimal opening = BigDecimal.valueOf(amount)
               .setScale(2, RoundingMode.HALF_UP);
           boolean saved = accountDAO.create(
               accountNumber, dbType, opening, "Gaborone",
               customerId, null, null
           );
           if (!saved) {
               throw new IllegalArgumentException(
                   "Could not save account. Account number may already exist."
          );

            }

            transactionDAO.record(accountNumber, "OPENING DEPOSIT", opening);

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

            if (amount <= 0) {

                throw new IllegalArgumentException(

                    "Deposit amount must be greater than zero."

                );
                
       }
          
            Customer customer =

                CustomerController.getCustomerById(customerId);

            if (customer == null) {

                throw new IllegalArgumentException(

                    "Customer not found."

                );

            }

            boolean owned = false;

            List<String[]> rows = accountDAO.findByCustomer(customerId);

            for (String[] row : rows) {

                if (row[0].equals(accountNumber)) {

                    owned = true;

                    break;

                }

            }

            if (!owned) {

                accountView.getMessageLabel().setText(

                    "Account not found."

                );

                return;

            }

            BigDecimal deposit = BigDecimal.valueOf(amount)

                .setScale(2, RoundingMode.HALF_UP);

            BigDecimal newBalance =

                accountDAO.getBalance(accountNumber).add(deposit);

            accountDAO.updateBalance(accountNumber, newBalance);

            transactionDAO.record(accountNumber, "DEPOSIT", deposit);

            for (Account account : customer.getAccounts()) {

                if (account.getAccountNumber().equals(accountNumber)) {

                    account.deposit(amount);

                }

            }

            accountView.getMessageLabel().setText(

                "Deposit successful. New balance: BWP "

                + newBalance.toPlainString()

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
     private void payInterest() {
   try {
       String customerId =
           accountView.getCustomerIdField().getText();
       if (customerId.isBlank()) {
           throw new IllegalArgumentException(
               "Enter the Customer ID first."
           );
       }
       if (CustomerController.getCustomerById(customerId) == null) {
           throw new IllegalArgumentException("Customer not found.");
       }
       List<String[]> rows = accountDAO.findByCustomer(customerId);
       BigDecimal total = BigDecimal.ZERO;
       int count = 0;
       for (String[] row : rows) {
           BigDecimal rate;
           if (row[1].equals("INVESTMENT")) {
               rate = new BigDecimal("0.05");
           } else if (row[1].equals("SAVINGS")) {
               rate = new BigDecimal("0.0005");
           } else {
               continue;
           }
           BigDecimal balance = new BigDecimal(row[2]);
           BigDecimal interest = balance.multiply(rate)
               .setScale(2, RoundingMode.HALF_UP);
           accountDAO.updateBalance(row[0], balance.add(interest));
           transactionDAO.record(row[0], "INTEREST", interest);
           total = total.add(interest);
           count++;
       }
       if (count == 0) {
           accountView.getMessageLabel().setText(
               "No interest-bearing accounts for this customer."
           );
       } else {
           accountView.getMessageLabel().setText(
               "Interest paid on " + count + " account(s): BWP "
               + total.toPlainString()
           );
       }
   } catch (IllegalArgumentException e) {
       accountView.getMessageLabel().setText(e.getMessage());
   }
} 
    }
 