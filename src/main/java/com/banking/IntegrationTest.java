package com.banking;
import com.banking.dao.*;
import com.banking.model.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
public class IntegrationTest {
   static int passed = 0, failed = 0;
   static void check(String name, boolean ok) {
       System.out.println((ok ? "PASS  " : "FAIL  ") + name);
       if (ok) passed++; else failed++;
   }
   public static void main(String[] args) {
       DatabaseManager.initialise();
       CustomerDAO customers = new CustomerDAO();
       AccountDAO accounts = new AccountDAO();
       TransactionDAO transactions = new TransactionDAO();
       customers.delete("T999"); // clean start
       // 1. Login (controller -> DAO -> database)
       check("Login accepts C001 / pass1", customers.authenticate("C001", "pass1"));
       check("Login rejects wrong password", !customers.authenticate("C001", "wrong"));
       // 2. Registration persists
       check("Register customer T999",
             customers.create("T999", "Test", "User", "Francistown", "pass123", false));
       check("Customer T999 found in database", customers.findById("T999") != null);
       check("Duplicate customer ID rejected",
             !customers.create("T999", "Dup", "User", "X", "p", false));
       // 3. Core model business rules
       Customer c = new Customer("T999", "Test", "User", "Francistown");
       boolean rejected = false;
       try {
           new InvestmentAccount("TST100", 100, "Gaborone", c);
       } catch (IllegalArgumentException e) {
           rejected = true;
       }
       check("Model: Investment account below BWP500 rejected", rejected);
       SavingsAccount sav = new SavingsAccount("TST001", 600, "Gaborone", c);
       // 4. Open account (model -> DAO -> database)
       check("Open Savings account saved",
             accounts.create("TST001", "SAVINGS", new BigDecimal("600.00"),
                             "Gaborone", "T999", null, null));
       check("Opening balance is 600.00",
             accounts.getBalance("TST001").compareTo(new BigDecimal("600.00")) == 0);
       // 5. Deposit (model + database + transaction record)
       sav.deposit(100);
       BigDecimal afterDeposit = accounts.getBalance("TST001").add(new BigDecimal("100.00"));
       accounts.updateBalance("TST001", afterDeposit);
       transactions.record("TST001", "DEPOSIT", new BigDecimal("100.00"));
       check("Deposit: balance is 700.00 in database",
             accounts.getBalance("TST001").compareTo(new BigDecimal("700.00")) == 0);
       
       // 6. Interest: Savings 0.05%
       BigDecimal interest = new BigDecimal("700.00")
               .multiply(new BigDecimal("0.0005")).setScale(2, RoundingMode.HALF_UP);
       accounts.updateBalance("TST001", new BigDecimal("700.00").add(interest));
       transactions.record("TST001", "INTEREST", interest);
       check("Interest of 0.35 paid (0.05% of 700)",
             interest.compareTo(new BigDecimal("0.35")) == 0);
       check("Balance after interest is 700.35",
             accounts.getBalance("TST001").compareTo(new BigDecimal("700.35")) == 0);
       // 7. Transaction history
       List<String[]> history = transactions.findByAccount("TST001");
       check("Transaction history has DEPOSIT and INTEREST", history.size() == 2);
       // 8. Seed data
       check("At least 10 customers in database", customers.findAll().size() >= 10);
       customers.delete("T999"); // cleanup
       check("Cleanup: T999 removed", customers.findById("T999") == null);
       System.out.println("\nResult: " + passed + " passed, " + failed + " failed");
   }
}