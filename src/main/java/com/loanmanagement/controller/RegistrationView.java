
package com.loanmanagement.controller;

import com.loanmanagement.dao.CustomerDAO;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Modality;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import javafx.geometry.Pos;
import javafx.geometry.Insets;

import javafx.scene.paint.Color;

public class RegistrationView {

    public void show(Stage stage) {

        Label heading = new Label("Create Your Account");

        heading.setStyle(
            "-fx-font-size: 28px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label subtitle = new Label(
            "Register to access your Loan Management account"
        );

        subtitle.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-text-fill: #788579;"
        );

        Label brand = new Label("LMS");

        brand.setStyle(
            "-fx-font-size: 17px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #C6A969;"
        );

        TextField nameField = new TextField();
        TextField usernameField = new TextField();
        TextField emailField = new TextField();
        TextField phoneField = new TextField();
        TextField dobField = new TextField();
        TextField addressField = new TextField();

        PasswordField passwordField = new PasswordField();
        PasswordField confirmPasswordField = new PasswordField();

        nameField.setPromptText("Enter full name");
        usernameField.setPromptText("Choose username");
        emailField.setPromptText("Enter email address");
        phoneField.setPromptText("Enter phone number");
        dobField.setPromptText("YYYY-MM-DD");
        addressField.setPromptText("Enter your address");
        passwordField.setPromptText("Create password");
        confirmPasswordField.setPromptText("Confirm password");

        String fieldStyle =
            "-fx-background-color: #F5F7F2;" +
            "-fx-border-color: #D4DDD0;" +
            "-fx-border-radius: 7px;" +
            "-fx-background-radius: 7px;" +
            "-fx-padding: 10px;" +
            "-fx-font-size: 13px;";

        TextField[] textFields = {
            nameField, usernameField, emailField,
            phoneField, dobField, addressField,
            passwordField, confirmPasswordField
        };

        for (TextField field : textFields) {
            field.setStyle(fieldStyle);
            field.setPrefHeight(40);
        }

        GridPane form = new GridPane();

        form.setHgap(20);
        form.setVgap(13);

        addField(form, "Full Name", nameField, 0, 0);
        addField(form, "Username", usernameField, 1, 0);

        addField(form, "Email Address", emailField, 0, 1);
        addField(form, "Phone Number", phoneField, 1, 1);

        addField(form, "Date of Birth", dobField, 0, 2);
        addField(form, "Address", addressField, 1, 2);

        addField(form, "Password", passwordField, 0, 3);
        addField(form, "Confirm Password",
                 confirmPasswordField, 1, 3);

        ColumnConstraints column1 = new ColumnConstraints();
        ColumnConstraints column2 = new ColumnConstraints();

        column1.setPercentWidth(50);
        column2.setPercentWidth(50);

        form.getColumnConstraints().addAll(column1, column2);

        Button registerButton = new Button("Create Account");

        registerButton.setOnAction(e -> {

            String fullName = nameField.getText().trim();
            String username = usernameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String dob = dobField.getText().trim();
            String address = addressField.getText().trim();

            String password = passwordField.getText();
            String confirmPassword = confirmPasswordField.getText();

            String error = null;

            if (fullName.isEmpty() || username.isEmpty() ||
                email.isEmpty() || phone.isEmpty() ||
                dob.isEmpty() || address.isEmpty() ||
                password.isEmpty() || confirmPassword.isEmpty()) {

                error = "Please fill in all the fields.";

            } else if (username.length() < 4) {

                error = "Username must contain at least 4 characters.";

            } else if (!email.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

                error = "Please enter a valid email address.";

            } else if (!phone.matches("[0-9]{10}")) {

                error = "Phone number must contain exactly 10 digits.";

            } else if (password.length() < 8) {

                error = "Password must contain at least 8 characters.";

            } else if (!password.equals(confirmPassword)) {

                error = "Passwords do not match.";

            } else {

                try {

                    LocalDate birthDate = LocalDate.parse(dob);

                    if (!birthDate.isBefore(LocalDate.now())) {
                        error = "Date of birth must be in the past.";
                    }

                } catch (DateTimeParseException ex) {

                    error = "Please enter date in YYYY-MM-DD format.";
                }
            }

            if (error != null) {

                showStyledAlert(
                    Alert.AlertType.ERROR,
                    "Registration Error",
                    "Invalid Registration Details",
                    error,
                    stage
                );

            } else {

                CustomerDAO customerDAO = new CustomerDAO();

                boolean registered = customerDAO.registerCustomer(
                    fullName,
                    username,
                    email,
                    phone,
                    dob,
                    address,
                    password
                );

                if (registered) {

                    showStyledAlert(
                        Alert.AlertType.INFORMATION,
                        "Registration Successful",
                        "Account Created Successfully",
                        "Your account has been created. You can now log in.",
                        stage
                    );

                    nameField.clear();
                    usernameField.clear();
                    emailField.clear();
                    phoneField.clear();
                    dobField.clear();
                    addressField.clear();
                    passwordField.clear();
                    confirmPasswordField.clear();

                } else {

                    showStyledAlert(
                        Alert.AlertType.ERROR,
                        "Registration Failed",
                        "Account Could Not Be Created",
                        "This username or email may already exist. Please check your details and try again.",
                        stage
                    );
                }
            }

        });

        registerButton.setMaxWidth(Double.MAX_VALUE);
        registerButton.setPrefHeight(43);

        registerButton.setStyle(
            "-fx-background-color: #344E41;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 15px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8px;" +
            "-fx-cursor: hand;"
        );

        Button backButton = new Button("Back to Login");

        backButton.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #526B58;" +
            "-fx-font-size: 13px;" +
            "-fx-cursor: hand;"
        );

        backButton.setOnAction(e -> {
            new com.loanmanagement.Main().start(stage);
        });

        VBox card = new VBox(16);

        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(35, 40, 35, 40));
        card.setMaxWidth(750);

        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 18px;"
        );

        card.getChildren().addAll(
            brand,
            heading,
            subtitle,
            form,
            registerButton,
            backButton
        );

        VBox root = new VBox(card);

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));

        root.setStyle(
            "-fx-background-color: #F5F1E8;"
        );

        ScrollPane scrollPane = new ScrollPane(root);

        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);

        scrollPane.setStyle(
            "-fx-background: #F5F1E8;" +
            "-fx-background-color: #F5F1E8;"
        );

        Scene scene = new Scene(scrollPane, 1000, 700);

stage.setTitle("Customer Registration");
stage.setScene(scene);
stage.show();
    }

    private void addField(
            GridPane grid,
            String labelText,
            Control field,
            int column,
            int row) {

        Label label = new Label(labelText);

        label.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        VBox container = new VBox(7, label, field);

        grid.add(container, column, row);
    }

    private void showStyledAlert(
            Alert.AlertType type,
            String title,
            String header,
            String message,
            Stage owner) {

        Stage popup = new Stage();

        popup.initOwner(owner);
        popup.initModality(Modality.WINDOW_MODAL);
        popup.initStyle(StageStyle.TRANSPARENT);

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

        Label icon = new Label(
            type == Alert.AlertType.ERROR ? "!" : "✓"
        );

        String iconColor =
            type == Alert.AlertType.ERROR ? "#A65D52" : "#527A60";

        icon.setStyle(
            "-fx-font-size: 25px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: white;" +
            "-fx-background-color: " + iconColor + ";" +
            "-fx-background-radius: 50%;" +
            "-fx-min-width: 42px;" +
            "-fx-min-height: 42px;" +
            "-fx-alignment: center;"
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
}
