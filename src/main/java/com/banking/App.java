package com.banking;

import com.banking.view.LoginView;

import com.banking.controller.LoginController;
import javafx.application.Application;

import javafx.scene.Scene;

import javafx.stage.Stage;

public class App extends Application {

    @Override

    public void start(Stage primaryStage) {
        com.banking.dao.DatabaseManager.initialise();

        LoginView loginView = new LoginView();

        new LoginController(loginView, primaryStage);

        Scene scene = new Scene(loginView, 400, 350);

        primaryStage.setTitle("Banking System");

        primaryStage.setScene(scene);

        primaryStage.show();

    }

    public static void main(String[] args) {

        launch(args);

    }

}
