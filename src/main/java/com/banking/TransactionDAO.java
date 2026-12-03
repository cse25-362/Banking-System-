package com.banking.dao;

import java.math.BigDecimal;

import java.sql.*;

import java.util.ArrayList;

import java.util.List;

public class TransactionDAO {

    public boolean record(String accountNumber, String type, BigDecimal amount) {

        String sql = "INSERT INTO transactions (account_number, type, amount) VALUES (?,?,?)";

        try (Connection c = DatabaseManager.getConnection();

             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, accountNumber);

            ps.setString(2, type);

            ps.setBigDecimal(3, amount);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {

            return false;

        }

    }

    // each row: type, amount, created_at

    public List<String[]> findByAccount(String accountNumber) {

        List<String[]> list = new ArrayList<>();

        String sql = "SELECT type, amount, created_at FROM transactions "

                   + "WHERE account_number = ? ORDER BY id";

        try (Connection c = DatabaseManager.getConnection();

             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, accountNumber);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                list.add(new String[] {rs.getString(1),

                        rs.getBigDecimal(2).toPlainString(),

                        rs.getTimestamp(3).toString()});

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return list;

    }

}
 