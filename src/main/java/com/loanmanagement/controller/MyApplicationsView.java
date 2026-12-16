package com.loanmanagement.controller;

import com.loanmanagement.dao.LoanDAO;
import com.loanmanagement.model.LoanApplicationRecord;

import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.geometry.Insets;
import javafx.geometry.Pos;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MyApplicationsView {

    private final LoanDAO loanDAO = new LoanDAO();

    public void show(Stage stage, String username) {

        Label brand = new Label("LMS");

        brand.setStyle(
            "-fx-font-size: 20px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #C6A969;"
        );

        Label heading = new Label("My Applications");

        heading.setStyle(
            "-fx-font-size: 28px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label subtitle = new Label(
            "View all your submitted loan applications."
        );

        subtitle.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #788579;"
        );

        TableView<LoanApplicationRecord> table =
                new TableView<>();

        table.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN
        );

        table.setPrefHeight(400);

        TableColumn<LoanApplicationRecord, Integer> idColumn =
                new TableColumn<>("Application ID");

        idColumn.setCellValueFactory(
            new PropertyValueFactory<>("applicationId")
        );

        TableColumn<LoanApplicationRecord, String> typeColumn =
                new TableColumn<>("Loan Type");

        typeColumn.setCellValueFactory(
            new PropertyValueFactory<>("loanType")
        );

        TableColumn<LoanApplicationRecord, Long> amountColumn =
                new TableColumn<>("Requested Amount");

        amountColumn.setCellValueFactory(
            new PropertyValueFactory<>("requestedAmount")
        );

        amountColumn.setCellFactory(column ->
            new TableCell<LoanApplicationRecord, Long>() {

                @Override
                protected void updateItem(Long amount, boolean empty) {

                    super.updateItem(amount, empty);

                    if (empty || amount == null) {
                        setText(null);
                    } else {
                        setText("Rs. " + amount);
                    }
                }
            }
        );

        TableColumn<LoanApplicationRecord, Integer> tenureColumn =
                new TableColumn<>("Tenure");

        tenureColumn.setCellValueFactory(
            new PropertyValueFactory<>("tenureMonths")
        );

        tenureColumn.setCellFactory(column ->
            new TableCell<LoanApplicationRecord, Integer>() {

                @Override
                protected void updateItem(Integer tenure, boolean empty) {

                    super.updateItem(tenure, empty);

                    if (empty || tenure == null) {
                        setText(null);
                    } else {
                        setText(tenure + " months");
                    }
                }
            }
        );

        TableColumn<LoanApplicationRecord, Double> rateColumn =
                new TableColumn<>("Interest Rate");

        rateColumn.setCellValueFactory(
            new PropertyValueFactory<>("interestRate")
        );

        rateColumn.setCellFactory(column ->
            new TableCell<LoanApplicationRecord, Double>() {

                @Override
                protected void updateItem(Double rate, boolean empty) {

                    super.updateItem(rate, empty);

                    if (empty || rate == null) {
                        setText(null);
                    } else {
                        setText(rate + "%");
                    }
                }
            }
        );

        TableColumn<LoanApplicationRecord, String> dateColumn =
                new TableColumn<>("Application Date");

        dateColumn.setCellValueFactory(
            new PropertyValueFactory<>("applicationDate")
        );

        TableColumn<LoanApplicationRecord, String> statusColumn =
                new TableColumn<>("Status");

        statusColumn.setCellValueFactory(
            new PropertyValueFactory<>("status")
        );

        table.getColumns().add(idColumn);
        table.getColumns().add(typeColumn);
        table.getColumns().add(amountColumn);
        table.getColumns().add(tenureColumn);
        table.getColumns().add(rateColumn);
        table.getColumns().add(dateColumn);
        table.getColumns().add(statusColumn);

        ArrayList<LoanApplicationRecord> applications =
                loanDAO.getCustomerApplications(username);

        ObservableList<LoanApplicationRecord> applicationList =
                FXCollections.observableArrayList(applications);

        table.setItems(applicationList);

        Label emptyLabel = new Label(
            "You have not submitted any loan applications yet."
        );

        emptyLabel.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #788579;"
        );

        table.setPlaceholder(emptyLabel);

        Button viewDetailsButton = new Button("View Details");

        viewDetailsButton.setStyle(
            "-fx-background-color: #C6A969;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8px;" +
            "-fx-padding: 10px 20px;" +
            "-fx-cursor: hand;"
        );

        
viewDetailsButton.setOnAction(e -> {

    LoanApplicationRecord selected =
            table.getSelectionModel().getSelectedItem();

    if (selected == null) {
        showMessage("Please select an application first.", stage);
        return;
    }

    new ApplicationDetailsView().show(
            stage,
            username,
            selected.getApplicationId()
    );
});

        Button backButton = new Button("Back to Dashboard");

        backButton.setStyle(
            "-fx-background-color: #344E41;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-background-radius: 8px;" +
            "-fx-padding: 10px 20px;" +
            "-fx-cursor: hand;"
        );

        backButton.setOnAction(e -> {

            new CustomerDashboardView().show(
                stage, username, "CUSTOMER"
            );
        });

        HBox buttons = new HBox(
            15,
            viewDetailsButton,
            backButton
        );

        buttons.setAlignment(Pos.CENTER_LEFT);

        VBox card = new VBox(
            20,
            brand,
            heading,
            subtitle,
            table,
            buttons
        );

        card.setAlignment(Pos.CENTER_LEFT);

        card.setPadding(
            new Insets(35, 35, 35, 35)
        );

        card.setMaxWidth(1200);

        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 18px;"
        );

        VBox root = new VBox(card);

        root.setAlignment(Pos.CENTER);

        root.setPadding(
            new Insets(25)
        );

        root.setStyle(
            "-fx-background-color: #F5F1E8;"
        );

        ScrollPane scrollPane = new ScrollPane(root);

        scrollPane.setFitToWidth(true);

        scrollPane.setStyle(
            "-fx-background: #F5F1E8;" +
            "-fx-background-color: #F5F1E8;"
        );

        Scene scene = new Scene(scrollPane, 1100, 700);

        stage.setTitle("My Applications");
        stage.setScene(scene);
        stage.show();
    }
    private void showMessage(String message, Stage owner) {

        Alert alert = new Alert(
            Alert.AlertType.INFORMATION
        );

        alert.setTitle("My Applications");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.initOwner(owner);

        alert.showAndWait();
    }
}
