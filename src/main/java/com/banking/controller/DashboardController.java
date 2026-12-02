package com.banking.controller;
import com.banking.view.*;
import javafx.scene.Scene;
import javafx.stage.Stage;
public class DashboardController {
   private DashboardView dashboardView;
   private Stage stage;
   public DashboardController(DashboardView dashboardView,
                             Stage stage) {
       this.dashboardView = dashboardView;
       this.stage = stage;
       dashboardView.getCustomerButton().setOnAction(
           event -> openCustomerRegistration()
       );
       dashboardView.getAccountButton().setOnAction(
           event -> openAccountManagement()
       );
       dashboardView.getLogoutButton().setOnAction(
           event -> logout()
       );
   }
   private void openCustomerRegistration() {
       CustomerView view = new CustomerView();
       new CustomerController(view);
       stage.setScene(new Scene(view, 450, 400));
       stage.setTitle("Customer Registration");
       stage.show();
   }
   private void openAccountManagement() {
       AccountView view = new AccountView();
       new AccountController(view);
       stage.setScene(new Scene(view, 450, 400));
       stage.setTitle("Account Management");
       stage.show();
   }
   private void logout() {
       LoginView view = new LoginView();
       new LoginController(view, stage);
       stage.setScene(new Scene(view, 400, 350));
       stage.setTitle("Customer Login");
       stage.show();
   }
}