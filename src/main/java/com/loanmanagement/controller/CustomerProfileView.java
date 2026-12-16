package com.loanmanagement.controller;

import com.loanmanagement.dao.CustomerDAO;
import com.loanmanagement.model.Customer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class CustomerProfileView {

    public void show(Stage stage, String username) {

        CustomerDAO customerDAO = new CustomerDAO();

        Customer customer =
                customerDAO.getCustomerByUsername(username);

        if (customer == null) {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Profile Error");
            alert.setHeaderText("Unable to Load Profile");
            alert.setContentText(
                "Customer details could not be found."
            );
            alert.showAndWait();

            new CustomerDashboardView().show(
                stage, username, "CUSTOMER"
            );

            return;
        }

        Label brand = new Label("LMS");
        brand.setStyle(
            "-fx-font-size: 25px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Button backButton = new Button("Back to Dashboard");

        backButton.setStyle(
            "-fx-background-color: #344E41;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8px;" +
            "-fx-padding: 9 20;" +
            "-fx-cursor: hand;"
        );

        backButton.setOnAction(e ->
            new CustomerDashboardView().show(
                stage, username, "CUSTOMER"
            )
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox navigation = new HBox(
            20, brand, spacer, backButton
        );

        navigation.setAlignment(Pos.CENTER_LEFT);
        navigation.setPadding(
            new Insets(20, 45, 20, 45)
        );
        navigation.setStyle("-fx-background-color: white;");

        Label heading = new Label("My Profile");
        heading.setStyle(
            "-fx-font-size: 30px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label subtitle = new Label(
            "View your personal and account information."
        );

        subtitle.setStyle(
            "-fx-font-size: 15px;" +
            "-fx-text-fill: #788579;"
        );

        VBox headingSection = new VBox(
            10, heading, subtitle
        );

        headingSection.setPadding(
            new Insets(30, 0, 15, 0)
        );

        Label personalHeading =
                new Label("Personal Information");

        personalHeading.setStyle(
            "-fx-font-size: 20px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        GridPane detailsGrid = new GridPane();

        detailsGrid.setHgap(40);
        detailsGrid.setVgap(25);

        detailsGrid.add(
            createDetail("Customer ID",
                String.valueOf(customer.getCustomerId())),
            0, 0
        );

        detailsGrid.add(
            createDetail("Full Name",
                customer.getFullName()),
            1, 0
        );

        detailsGrid.add(
            createDetail("Username", username),
            0, 1
        );

        detailsGrid.add(
            createDetail("Email Address",
                customer.getEmail()),
            1, 1
        );

        detailsGrid.add(
            createDetail("Phone Number",
                customer.getPhone()),
            0, 2
        );

        detailsGrid.add(
            createDetail("Date of Birth",
                customer.getDateOfBirth()),
            1, 2
        );

        detailsGrid.add(
            createDetail("Address",
                customer.getAddress()),
            0, 3
        );

        ColumnConstraints col1 = new ColumnConstraints();
        ColumnConstraints col2 = new ColumnConstraints();

        col1.setPercentWidth(50);
        col2.setPercentWidth(50);

        detailsGrid.getColumnConstraints().add(col1);
        detailsGrid.getColumnConstraints().add(col2);

        VBox profileCard = new VBox(
            25, personalHeading, detailsGrid
        );

        profileCard.setPadding(new Insets(30));
        profileCard.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 15px;" +
            "-fx-border-color: #DCE4D8;" +
            "-fx-border-radius: 15px;"
        );

        VBox content = new VBox(
            25, headingSection, profileCard
        );

        content.setPadding(
            new Insets(20, 55, 40, 55)
        );

        VBox root = new VBox(navigation, content);
        root.setStyle("-fx-background-color: #F5F1E8;");

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);

        scrollPane.setStyle(
            "-fx-background: #F5F1E8;" +
            "-fx-background-color: #F5F1E8;"
        );

        Scene scene = new Scene(scrollPane, 1050, 750);

        stage.setTitle("My Profile");
        stage.setScene(scene);
        stage.setMinWidth(850);
        stage.setMinHeight(650);
        stage.show();
    }

    private VBox createDetail(String label, String value) {

        Label fieldLabel = new Label(label);

        fieldLabel.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-text-fill: #788579;"
        );

        Label fieldValue = new Label(
            value == null || value.isBlank()
                ? "Not provided"
                : value
        );

        fieldValue.setWrapText(true);

        fieldValue.setStyle(
            "-fx-font-size: 16px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        return new VBox(8, fieldLabel, fieldValue);
    }
}
