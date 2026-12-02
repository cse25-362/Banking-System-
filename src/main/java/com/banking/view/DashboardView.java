package com.banking.view;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
public class DashboardView extends VBox {
   private Label welcomeLabel;
   private Button customerButton;
   private Button accountButton;
   private Button logoutButton;
   public DashboardView() {
       setSpacing(20);
       setPadding(new Insets(25));
       welcomeLabel = new Label("Welcome to the Banking System");
       customerButton = new Button("Customer Registration");
       accountButton = new Button("Account Management");
       logoutButton = new Button("Logout");
       getChildren().addAll(
           welcomeLabel,
           customerButton,
           accountButton,
           logoutButton
       );
   }
   public Button getCustomerButton() {
       return customerButton;
   }
   public Button getAccountButton() {
       return accountButton;
   }
   public Button getLogoutButton() {
       return logoutButton;
   }
}