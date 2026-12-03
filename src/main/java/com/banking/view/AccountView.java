package com.banking.view;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
public class AccountView extends VBox {
   private TextField customerIdField;
   private TextField accountNumberField;
   private TextField amountField;
   private ComboBox<String> accountTypeBox;
   private Button createAccountButton;
   private Button depositButton;
   private Button payInterestButton = new Button("Pay Interest");
   private Label messageLabel;
   public AccountView() {
       setSpacing(12);
       setPadding(new Insets(20));
       Label title = new Label("BANKING SYSTEM");
       Label subtitle = new Label("Account Management");
       customerIdField = new TextField();
       customerIdField.setPromptText("Enter Customer ID");
       accountNumberField = new TextField();
       accountNumberField.setPromptText("Enter Account Number");
       amountField = new TextField();
       amountField.setPromptText("Enter Amount");
       accountTypeBox = new ComboBox<>();
       accountTypeBox.getItems().addAll(
           "Savings Account",
           "Investment Account",
           "Cheque Account"
       );
       accountTypeBox.setPromptText("Select Account Type");
       createAccountButton = new Button("Create Account");
       depositButton = new Button("Deposit");
       messageLabel = new Label();
       getChildren().addAll(
           title,
           subtitle,
           customerIdField,
           accountNumberField,
           accountTypeBox,
           amountField,
           createAccountButton,
           depositButton,
           payInterestButton,
           messageLabel
       );
   }
   public TextField getCustomerIdField() {
       return customerIdField;
   }
   public TextField getAccountNumberField() {
       return accountNumberField;
   }
   public TextField getAmountField() {
       return amountField;
   }
   public ComboBox<String> getAccountTypeBox() {
       return accountTypeBox;
   }
   public Button getCreateAccountButton() {
       return createAccountButton;
   }
   public Button getDepositButton() {
       return depositButton;
   }
   public Button getPayInterestButton() {
       return payInterestButton;
   }
   public Label getMessageLabel() {
       return messageLabel;
   }
}
