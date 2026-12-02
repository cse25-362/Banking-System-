package com.banking.controller;
import com.banking.model.Customer;
import com.banking.view.CustomerView;
import java.util.HashMap;
import java.util.Map;
public class CustomerController {
   private CustomerView customerView;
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
       if (customers.containsKey(customerId)) {
           customerView.getMessageLabel().setText(
               "Customer ID already exists."
           );
           return;
       }
       Customer customer = new Customer(
           customerId, firstName, surname, address
       );
       customers.put(customerId, customer);
       customerView.getMessageLabel().setText(
           "Customer registered successfully: "
           + customer.getFullName()
       );
   }
   public static Customer getCustomerById(String customerId) {
       return customers.get(customerId);
   }
}