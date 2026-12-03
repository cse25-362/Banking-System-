package com.banking.controller;
import com.banking.dao.CustomerDAO;
import com.banking.view.LoginView;
import com.banking.view.DashboardView;
import javafx.scene.Scene;
import javafx.stage.Stage;
public class LoginController {
   private LoginView loginView;
   private Stage stage;
   public LoginController(LoginView loginView, Stage stage) {
       this.loginView = loginView;
       this.stage = stage;
       loginView.getLoginButton().setOnAction(event -> login());
   }
   private void login() {
       String customerId =
           loginView.getCustomerIdField().getText();
       String password =
           loginView.getPasswordField().getText();
       if (customerId.isBlank() || password.isBlank()) {
           loginView.getMessageLabel().setText(
               "Please enter your Customer ID and Password."
           );
       } else if (!new CustomerDAO().authenticate(customerId, password)) {
           loginView.getMessageLabel().setText("Invalid Customer ID or Password.");
       } else {
           DashboardView dashboardView = new DashboardView();
           new DashboardController(dashboardView, stage);
           Scene scene = new Scene(dashboardView, 400, 350);
           stage.setScene(scene);
           stage.setTitle("Banking System Dashboard");
           stage.show();
       }
   }
}