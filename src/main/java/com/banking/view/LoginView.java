package com.banking.view;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
public class LoginView extends VBox {
   private TextField customerIdField;
   private PasswordField passwordField;
   private Button loginButton;
   private Label messageLabel;
   public LoginView() {
       setSpacing(15);
       setPadding(new Insets(25));
       Label title = new Label("BANKING SYSTEM");
       Label subtitle = new Label("Customer Login");
       customerIdField = new TextField();
       customerIdField.setPromptText("Enter Customer ID");
       passwordField = new PasswordField();
       passwordField.setPromptText("Enter Password");
       loginButton = new Button("Login");
       messageLabel = new Label();
       getChildren().addAll(
           title,
           subtitle,
           customerIdField,
           passwordField,
           loginButton,
           messageLabel
       );
   }
   public TextField getCustomerIdField() {
       return customerIdField;
   }
   public PasswordField getPasswordField() {
       return passwordField;
   }
   public Button getLoginButton() {
       return loginButton;
   }
   public Label getMessageLabel() {
       return messageLabel;
   }
}
