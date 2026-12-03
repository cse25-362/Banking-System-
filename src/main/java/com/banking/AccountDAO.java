package com.banking.dao;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class AccountDAO {
   public boolean create(String accountNumber, String type, BigDecimal balance,
                         String branch, String customerId,
                         String companyName, String companyAddress) {
       String sql = "INSERT INTO accounts VALUES (?,?,?,?,?,?,?)";
       try (Connection c = DatabaseManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)) {
           ps.setString(1, accountNumber);
           ps.setString(2, type);
           ps.setBigDecimal(3, balance);
           ps.setString(4, branch);
           ps.setString(5, customerId);
           ps.setString(6, companyName);
           ps.setString(7, companyAddress);
           return ps.executeUpdate() == 1;
       } catch (SQLException e) {
           return false;
       }
   }
   // each row: accountNumber, type, balance, branch
   public List<String[]> findByCustomer(String customerId) {
       List<String[]> list = new ArrayList<>();
       String sql = "SELECT account_number, account_type, balance, branch "
                  + "FROM accounts WHERE customer_id = ?";
       try (Connection c = DatabaseManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)) {
           ps.setString(1, customerId);
           ResultSet rs = ps.executeQuery();
           while (rs.next()) {
               list.add(new String[] {rs.getString(1), rs.getString(2),
                       rs.getBigDecimal(3).toPlainString(), rs.getString(4)});
           }
       } catch (SQLException e) {
           e.printStackTrace();
       }
       return list;
   }
   public BigDecimal getBalance(String accountNumber) {
       String sql = "SELECT balance FROM accounts WHERE account_number = ?";
       try (Connection c = DatabaseManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)) {
           ps.setString(1, accountNumber);
           ResultSet rs = ps.executeQuery();
           if (rs.next()) return rs.getBigDecimal(1);
       } catch (SQLException e) {
           e.printStackTrace();
       }
       return null;
   }
   public boolean updateBalance(String accountNumber, BigDecimal newBalance) {
       String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";
       try (Connection c = DatabaseManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)) {
           ps.setBigDecimal(1, newBalance);
           ps.setString(2, accountNumber);
           return ps.executeUpdate() == 1;
       } catch (SQLException e) {
           return false;
       }
   }
   public boolean delete(String accountNumber) {
       try (Connection c = DatabaseManager.getConnection();
            PreparedStatement t = c.prepareStatement(
                "DELETE FROM transactions WHERE account_number=?");
            PreparedStatement a = c.prepareStatement(
                "DELETE FROM accounts WHERE account_number=?")) {
           t.setString(1, accountNumber); t.executeUpdate();
           a.setString(1, accountNumber);
           return a.executeUpdate() == 1;
       } catch (SQLException e) {
           return false;
       }
   }
}
