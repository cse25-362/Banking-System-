package com.banking.controller;

import com.banking.dao.CustomerDAO;

import com.banking.model.Customer;

import com.banking.view.CustomerView;

import java.util.HashMap;

import java.util.Map;

public class CustomerController {

    private CustomerView customerView;

    private CustomerDAO customerDAO = new CustomerDAO();

    private static Map<String, Customer> customers =

            new HashMap<>();

    public CustomerController(CustomerView customerView) {

        this.customerView = customerView;

        customerView.getSaveButton().setOnAction(

            event -> registerCustomer()

        );

    }

    private void registerCustomer() {

        String customerId =

            customerView.getCustomerIdField().getText();

        String firstName =

            customerView.getFirstNameField().getText();

        String surname =

            customerView.getSurnameField().getText();

        String address =

            customerView.getAddressField().getText();

        if (customerId.isBlank() || firstName.isBlank()

                || surname.isBlank() || address.isBlank()) {

            customerView.getMessageLabel().setText(

                "Please fill in all customer details."

            );

            return;

        }

        if (customers.containsKey(customerId)

                || customerDAO.findById(customerId) != null) {

            customerView.getMessageLabel().setText(

                "Customer ID already exists."

            );

            return;

        }

        Customer customer = new Customer(

            customerId, firstName, surname, address

        );

        boolean saved = customerDAO.create(

            customerId, firstName, surname, address, "pass123", false

        );

        if (!saved) {

            customerView.getMessageLabel().setText(

                "Could not save customer to the database."

            );

            return;

        }

        customers.put(customerId, customer);

        customerView.getMessageLabel().setText(

            "Customer registered successfully: "

            + customer.getFullName()

            + " (default password: pass123)"

        );

    }

    public static Customer getCustomerById(String customerId) {

        Customer c = customers.get(customerId);

        if (c == null) {

            String[] row = new CustomerDAO().findById(customerId);

            if (row != null) {

                c = new Customer(row[0], row[1], row[2], row[3]);

                customers.put(customerId, c);

            }

        }

        return c;

    }

}
 