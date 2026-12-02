package com.banking.view;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
public class CustomerView extends VBox {
   private TextField customerIdField;
   private TextField firstNameField;
   private TextField surnameField;
   private TextField addressField;
   private Button saveButton;
   private Label messageLabel;
   public CustomerView() {
       setSpacing(12);
       setPadding(new Insets(20));
       Label title = new Label("BANKING SYSTEM");
       Label subtitle = new Label("Customer Registration");
       customerIdField = new TextField();
       customerIdField.setPromptText("Enter Customer ID");
       firstNameField = new TextField();
       firstNameField.setPromptText("Enter First Name");
       surnameField = new TextField();
       surnameField.setPromptText("Enter Surname");
       addressField = new TextField();
       addressField.setPromptText("Enter Address");
       saveButton = new Button("Save Customer");
       messageLabel = new Label();
       getChildren().addAll(
           title,
           subtitle,
           customerIdField,
           firstNameField,
           surnameField,
           addressField,
           saveButton,
           messageLabel
       );
   }
   public TextField getCustomerIdField() {
       return customerIdField;
   }
   public TextField getFirstNameField() {
       return firstNameField;
   }
   public TextField getSurnameField() {
       return surnameField;
   }
   public TextField getAddressField() {
       return addressField;
   }
   public Button getSaveButton() {
       return saveButton;
   }
   public Label getMessageLabel() {
       return messageLabel;
   }
}