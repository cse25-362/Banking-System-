package com.banking.dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class CustomerDAO {
   public boolean create(String id, String first, String last,
                         String address, String password, boolean employed) {
       String sql = "INSERT INTO customers VALUES (?,?,?,?,?,?)";
       try (Connection c = DatabaseManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)) {
           ps.setString(1, id);
           ps.setString(2, first);
           ps.setString(3, last);
           ps.setString(4, address);
           ps.setString(5, password);
           ps.setBoolean(6, employed);
           return ps.executeUpdate() == 1;
       } catch (SQLException e) {
           return false;
       }
   }
   public String[] findById(String id) {
       String sql = "SELECT customer_id, first_name, surname, address, employed "
                  + "FROM customers WHERE customer_id = ?";
       try (Connection c = DatabaseManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)) {
           ps.setString(1, id);
           ResultSet rs = ps.executeQuery();
           if (rs.next()) {
               return new String[] {rs.getString(1), rs.getString(2),
                       rs.getString(3), rs.getString(4),
                       String.valueOf(rs.getBoolean(5))};
           }
       } catch (SQLException e) {
           e.printStackTrace();
       }
       return null;
   }
   public List<String[]> findAll() {
       List<String[]> list = new ArrayList<>();
       String sql = "SELECT customer_id, first_name, surname, address FROM customers";
       try (Connection c = DatabaseManager.getConnection();
            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery(sql)) {
           while (rs.next()) {
               list.add(new String[] {rs.getString(1), rs.getString(2),
                       rs.getString(3), rs.getString(4)});
           }
       } catch (SQLException e) {
           e.printStackTrace();
       }
       return list;
   }
   public boolean authenticate(String id, String password) {
       String sql = "SELECT 1 FROM customers WHERE customer_id = ? AND password = ?";
       try (Connection c = DatabaseManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)) {
           ps.setString(1, id);
           ps.setString(2, password);
           return ps.executeQuery().next();
       } catch (SQLException e) {
           return false;
       }
   }
   public boolean update(String id, String first, String last, String address) {
       String sql = "UPDATE customers SET first_name=?, surname=?, address=? "
                  + "WHERE customer_id=?";
       try (Connection c = DatabaseManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)) {
           ps.setString(1, first);
           ps.setString(2, last);
           ps.setString(3, address);
           ps.setString(4, id);
           return ps.executeUpdate() == 1;
       } catch (SQLException e) {
           return false;
       }
   }
   public boolean delete(String id) {
       try (Connection c = DatabaseManager.getConnection()) {
           try (PreparedStatement t = c.prepareStatement(
                   "DELETE FROM transactions WHERE account_number IN "
                 + "(SELECT account_number FROM accounts WHERE customer_id=?)");
                PreparedStatement a = c.prepareStatement(
                   "DELETE FROM accounts WHERE customer_id=?");
                PreparedStatement cu = c.prepareStatement(
                   "DELETE FROM customers WHERE customer_id=?")) {
               t.setString(1, id); t.executeUpdate();
               a.setString(1, id); a.executeUpdate();
               cu.setString(1, id);
               return cu.executeUpdate() == 1;
           }
       } catch (SQLException e) {
           return false;
       }
   }
}
