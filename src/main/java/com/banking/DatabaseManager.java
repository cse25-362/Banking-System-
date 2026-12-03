package com.banking.dao;

import java.sql.Connection;

import java.sql.DriverManager;

import java.sql.PreparedStatement;

import java.sql.ResultSet;

import java.sql.SQLException;

import java.sql.Statement;

public class DatabaseManager {

    private static final String URL = "jdbc:h2:C:/Users/MURPHY/bankdb";

    private static final String USER = "sa";

    private static final String PASS = "";

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USER, PASS);

    }

    public static void initialise() {

        try (Connection c = getConnection(); Statement st = c.createStatement()) {

            st.execute("CREATE TABLE IF NOT EXISTS customers ("

                + "customer_id VARCHAR(10) PRIMARY KEY,"

                + "first_name VARCHAR(50) NOT NULL,"

                + "surname VARCHAR(50) NOT NULL,"

                + "address VARCHAR(100),"

                + "password VARCHAR(50) NOT NULL,"

                + "employed BOOLEAN DEFAULT FALSE)");

            st.execute("CREATE TABLE IF NOT EXISTS accounts ("

                + "account_number VARCHAR(15) PRIMARY KEY,"

                + "account_type VARCHAR(15) NOT NULL,"

                + "balance DECIMAL(12,2) NOT NULL,"

                + "branch VARCHAR(50),"

                + "customer_id VARCHAR(10) NOT NULL,"

                + "company_name VARCHAR(100),"

                + "company_address VARCHAR(100),"

                + "FOREIGN KEY (customer_id) REFERENCES customers(customer_id))");

            st.execute("CREATE TABLE IF NOT EXISTS transactions ("

                + "id INT AUTO_INCREMENT PRIMARY KEY,"

                + "account_number VARCHAR(15) NOT NULL,"

                + "type VARCHAR(20) NOT NULL,"

                + "amount DECIMAL(12,2) NOT NULL,"

                + "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,"

                + "FOREIGN KEY (account_number) REFERENCES accounts(account_number))");

            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM customers");

            rs.next();

            if (rs.getInt(1) == 0) {

                seed(c);

            }

        } catch (SQLException e) {

            throw new RuntimeException("Database setup failed", e);

        }

    }

    private static void seed(Connection c) throws SQLException {

        String[] first = {"Kabo", "Thato", "Neo", "Lesego", "Mpho",

                          "Boitumelo", "Tshepo", "Naledi", "Onkabetse", "Palesa"};

        String[] last = {"Molefe", "Sebina", "Kgosi", "Moyo", "Dube",

                         "Phiri", "Seretse", "Mogapi", "Tau", "Ndlovu"};

        String[] types = {"SAVINGS", "INVESTMENT", "CHEQUE"};

        String cSql = "INSERT INTO customers VALUES (?,?,?,?,?,?)";

        String aSql = "INSERT INTO accounts VALUES (?,?,?,?,?,?,?)";

        try (PreparedStatement cs = c.prepareStatement(cSql);

             PreparedStatement as = c.prepareStatement(aSql)) {

            for (int i = 0; i < 10; i++) {

                String id = String.format("C%03d", i + 1);

                String type = types[i % 3];

                boolean employed = type.equals("CHEQUE");

                cs.setString(1, id);

                cs.setString(2, first[i]);

                cs.setString(3, last[i]);

                cs.setString(4, "Plot " + (100 + i) + ", Francistown");

                cs.setString(5, "pass" + (i + 1));

                cs.setBoolean(6, employed);

                cs.executeUpdate();

                as.setString(1, String.format("ACC%04d", i + 1));

                as.setString(2, type);

                as.setBigDecimal(3, new java.math.BigDecimal(

                        type.equals("INVESTMENT") ? 1000 : 500));

                as.setString(4, "Francistown");

                as.setString(5, id);

                as.setString(6, employed ? "Choppies" : null);

                as.setString(7, employed ? "Blue Jacket St, Francistown" : null);

                as.executeUpdate();

            }

        }

    }

}
 