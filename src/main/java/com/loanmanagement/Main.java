
package com.loanmanagement;

import com.loanmanagement.dao.UserDAO;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Modality;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.paint.Color;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Label brand = new Label("LMS");

        brand.setStyle(
            "-fx-font-size: 35px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #F5F1E8;"
        );

        Label leftTitle = new Label(
            "Smart Loans.\nBetter Financial Future."
        );

        leftTitle.setWrapText(true);

        leftTitle.setStyle(
            "-fx-font-size: 32px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #FFFFFF;"
        );

        Label description = new Label(
            "Manage your loans easily with a simple, " +
            "secure and reliable loan management system."
        );

        description.setWrapText(true);

        description.setStyle(
            "-fx-font-size: 15px;" +
            "-fx-text-fill: #E2E8DF;" +
            "-fx-line-spacing: 5px;"
        );

        Label feature1 = new Label("✓  Easy Loan Applications");
        Label feature2 = new Label("✓  Track Your Repayments");
        Label feature3 = new Label("✓  Manage Loan Details");

        String featureStyle =
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #F5F1E8;";

        feature1.setStyle(featureStyle);
        feature2.setStyle(featureStyle);
        feature3.setStyle(featureStyle);

        VBox leftContent = new VBox(25);

        leftContent.setAlignment(Pos.CENTER_LEFT);
        leftContent.setPadding(new Insets(55));

        leftContent.getChildren().addAll(
            brand,
            leftTitle,
            description,
            feature1,
            feature2,
            feature3
        );

        leftContent.setStyle(
            "-fx-background-color: linear-gradient(" +
            "to bottom right, #344E41, #3F6251);"
        );

        leftContent.setPrefWidth(420);
        leftContent.setMinWidth(350);
        leftContent.setMaxWidth(450);

        Label loginTitle = new Label("Welcome Back!");

        loginTitle.setStyle(
            "-fx-font-size: 29px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label loginSubtitle = new Label(
            "Login to access your account"
        );

        loginSubtitle.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #788579;"
        );

        Label usernameLabel = new Label("Username");

        usernameLabel.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        TextField usernameField = new TextField();

        usernameField.setPromptText("Enter your username");
        usernameField.setPrefHeight(45);

        usernameField.setStyle(
            "-fx-background-color: #E9EDE6;" +
            "-fx-border-color: #C8D2C4;" +
            "-fx-border-radius: 7px;" +
            "-fx-background-radius: 7px;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 10px;"
        );

        Label passwordLabel = new Label("Password");

        passwordLabel.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        PasswordField passwordField = new PasswordField();

        passwordField.setPromptText("Enter your password");
        passwordField.setPrefHeight(45);

        passwordField.setStyle(
            "-fx-background-color: #E9EDE6;" +
            "-fx-border-color: #C8D2C4;" +
            "-fx-border-radius: 7px;" +
            "-fx-background-radius: 7px;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 10px;"
        );

        Button loginButton = new Button("Login");

        loginButton.setPrefHeight(45);
        loginButton.setMaxWidth(Double.MAX_VALUE);

        loginButton.setStyle(
            "-fx-background-color: #344E41;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 15px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8px;" +
            "-fx-cursor: hand;"
        );

        loginButton.setOnAction(e -> {

            String username = usernameField.getText().trim();
            String password = passwordField.getText();

            if (username.isEmpty() || password.isEmpty()) {

                showStyledPopup(
                    stage,
                    "Login Error",
                    "Missing Details",
                    "Please enter both username and password.",
                    false
                );

                return;
            }

            UserDAO userDAO = new UserDAO();

            String role = userDAO.authenticateUser(
                username,
                password
            );

            if (role == null) {

                showStyledPopup(
                    stage,
                    "Login Failed",
                    "Invalid Credentials",
                    "Incorrect username or password. Please try again.",
                    false
                );

            } else {

                showStyledPopup(
                    stage,
                    "Login Successful",
                    "Welcome Back!",
                    "You have logged in successfully.",
                    true
                );

                // Redirect according to the user's role
                showDashboard(stage, username, role);
            }
        });

        Button registerButton = new Button("Create an Account");

        registerButton.setOnAction(e -> {
            new com.loanmanagement.controller.RegistrationView()
                    .show(stage);
        });

        registerButton.setPrefHeight(43);
        registerButton.setMaxWidth(Double.MAX_VALUE);

        registerButton.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #344E41;" +
            "-fx-border-color: #9BAE98;" +
            "-fx-border-radius: 8px;" +
            "-fx-background-radius: 8px;" +
            "-fx-font-size: 14px;" +
            "-fx-cursor: hand;"
        );

        Label footer = new Label("Loan Management System");

        footer.setStyle(
            "-fx-font-size: 12px;" +
            "-fx-text-fill: #929C8E;"
        );

        VBox rightContent = new VBox(15);

        rightContent.setAlignment(Pos.CENTER_LEFT);
        rightContent.setPadding(
            new Insets(60, 75, 60, 75)
        );

        rightContent.getChildren().addAll(
            loginTitle,
            loginSubtitle,
            new Label(""),
            usernameLabel,
            usernameField,
            passwordLabel,
            passwordField,
            loginButton,
            registerButton,
            footer
        );

        rightContent.setStyle(
            "-fx-background-color: #F5F1E8;"
        );

        HBox root = new HBox();

        HBox.setHgrow(rightContent, Priority.ALWAYS);

        root.getChildren().addAll(
            leftContent,
            rightContent
        );

        Scene scene = new Scene(root, 1000, 650);

stage.setTitle("Loan Management System");
stage.setScene(scene);
stage.setMinWidth(850);
stage.setMinHeight(600);
stage.show();
    }

    // Redirect users to the dashboard based on their role
    private void showDashboard(
            Stage stage,
            String username,
            String role) {

        if ("ADMIN".equalsIgnoreCase(role)) {

            new com.loanmanagement.controller.AdminDashboardView()
                    .show(stage, username);

        } else if ("CUSTOMER".equalsIgnoreCase(role)) {

            new com.loanmanagement.controller.CustomerDashboardView()
                    .show(stage, username, role);

        } else {

            showStyledPopup(
                stage,
                "Login Error",
                "Invalid User Role",
                "Your account has an unrecognized role.",
                false
            );
        }
    }

    private void showStyledPopup(
            Stage owner,
            String title,
            String header,
            String message,
            boolean success) {

        Stage popup = new Stage();

        popup.initOwner(owner);
        popup.initModality(Modality.WINDOW_MODAL);
        popup.initStyle(StageStyle.TRANSPARENT);

        Label icon = new Label(success ? "✓" : "!");

        icon.setStyle(
            "-fx-font-size: 25px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: white;" +
            "-fx-background-color: " +
            (success ? "#527A60" : "#A65D52") + ";" +
            "-fx-background-radius: 50%;" +
            "-fx-min-width: 42px;" +
            "-fx-min-height: 42px;" +
            "-fx-alignment: center;"
        );

        Label heading = new Label(header);

        heading.setWrapText(true);

        heading.setStyle(
            "-fx-font-size: 20px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label messageLabel = new Label(message);

        messageLabel.setWrapText(true);

        messageLabel.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #66776B;"
        );

        Button okButton = new Button("OK");

        okButton.setPrefWidth(100);
        okButton.setPrefHeight(38);

        okButton.setStyle(
            "-fx-background-color: #355548;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8px;" +
            "-fx-cursor: hand;"
        );

        okButton.setOnAction(e -> popup.close());

        HBox titleBox = new HBox(12, icon, heading);

        titleBox.setAlignment(Pos.CENTER_LEFT);

        VBox content = new VBox(
            20,
            titleBox,
            messageLabel,
            okButton
        );

        content.setAlignment(Pos.CENTER_LEFT);
        content.setPadding(new Insets(25));
        content.setMinWidth(390);

        content.setStyle(
            "-fx-background-color: #F5F1E8;" +
            "-fx-background-radius: 18px;" +
            "-fx-border-color: #C7D5C8;" +
            "-fx-border-radius: 18px;" +
            "-fx-border-width: 1.5px;"
        );

        StackPane root = new StackPane(content);

        root.setStyle(
            "-fx-background-color: transparent;"
        );

        Scene scene = new Scene(root);
        scene.setFill(Color.TRANSPARENT);

        popup.setScene(scene);
        popup.setTitle(title);

        popup.setOnShown(e -> {

            popup.setX(
                owner.getX() +
                (owner.getWidth() - popup.getWidth()) / 2
            );

            popup.setY(
                owner.getY() +
                (owner.getHeight() - popup.getHeight()) / 2
            );
        });

        popup.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
