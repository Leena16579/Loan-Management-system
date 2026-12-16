package com.loanmanagement.controller;

import com.loanmanagement.dao.LoanDAO;
import com.loanmanagement.model.AdminLoanApplicationRecord;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.geometry.Insets;
import javafx.geometry.Pos;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;

import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.ArrayList;

public class AdminApplicationsView {

    public void show(Stage stage, String username) {

        showApplications(stage, username, false);
    }

    public void showPending(Stage stage, String username) {

        showApplications(stage, username, true);
    }

    private void showApplications(
            Stage stage,
            String username,
            boolean pendingOnly) {

        Label brand = new Label("LMS");

        brand.setStyle(
            "-fx-font-size: 22px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #C6A969;"
        );

        Label heading = new Label(
            pendingOnly
                ? "Pending Loan Applications"
                : "All Loan Applications"
        );

        heading.setStyle(
            "-fx-font-size: 27px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label subtitle = new Label(
            pendingOnly
                ? "Review customer loan applications waiting for approval."
                : "View all customer loan applications."
        );

        subtitle.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #788579;"
        );

        TableView<AdminLoanApplicationRecord> table =
                new TableView<>();

        TableColumn<AdminLoanApplicationRecord, Integer> idColumn =
                new TableColumn<>("Application ID");

        idColumn.setCellValueFactory(
            new PropertyValueFactory<>("applicationId")
        );

        TableColumn<AdminLoanApplicationRecord, String> nameColumn =
                new TableColumn<>("Customer Name");

        nameColumn.setCellValueFactory(
            new PropertyValueFactory<>("customerName")
        );

        TableColumn<AdminLoanApplicationRecord, String> typeColumn =
                new TableColumn<>("Loan Type");

        typeColumn.setCellValueFactory(
            new PropertyValueFactory<>("loanType")
        );

        TableColumn<AdminLoanApplicationRecord, Double> amountColumn =
                new TableColumn<>("Amount");

        amountColumn.setCellValueFactory(
            new PropertyValueFactory<>("requestedAmount")
        );

        TableColumn<AdminLoanApplicationRecord, Integer> tenureColumn =
                new TableColumn<>("Tenure");

        tenureColumn.setCellValueFactory(
            new PropertyValueFactory<>("tenureMonths")
        );

        TableColumn<AdminLoanApplicationRecord, Double> rateColumn =
                new TableColumn<>("Interest Rate");

        rateColumn.setCellValueFactory(
            new PropertyValueFactory<>("interestRate")
        );

        TableColumn<AdminLoanApplicationRecord, String> dateColumn =
                new TableColumn<>("Application Date");

        dateColumn.setCellValueFactory(
            new PropertyValueFactory<>("applicationDate")
        );

        TableColumn<AdminLoanApplicationRecord, String> statusColumn =
                new TableColumn<>("Status");

        statusColumn.setCellValueFactory(
            new PropertyValueFactory<>("status")
        );

        table.getColumns().add(idColumn);
        table.getColumns().add(nameColumn);
        table.getColumns().add(typeColumn);
        table.getColumns().add(amountColumn);
        table.getColumns().add(tenureColumn);
        table.getColumns().add(rateColumn);
        table.getColumns().add(dateColumn);
        table.getColumns().add(statusColumn);

        table.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN
        );

        table.setPrefHeight(420);

        table.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #E5E0D5;" +
            "-fx-border-radius: 8px;"
        );

        try {

            LoanDAO loanDAO = new LoanDAO();

            ArrayList<AdminLoanApplicationRecord> records;

            if (pendingOnly) {

                records = loanDAO.getPendingApplicationsForAdmin();

            } else {

                records = loanDAO.getAllApplicationsForAdmin();
            }

            ObservableList<AdminLoanApplicationRecord> data =
                    FXCollections.observableArrayList(records);

            table.setItems(data);

        } catch (SQLException e) {

            showMessage(
                "Database Error",
                "Unable to load loan applications: " + e.getMessage()
            );
        }


Button reviewButton = new Button("Review Selected");

reviewButton.setStyle(
    "-fx-background-color: #C6A969;" +
    "-fx-text-fill: #344E41;" +
    "-fx-font-size: 14px;" +
    "-fx-font-weight: bold;" +
    "-fx-background-radius: 8px;" +
    "-fx-padding: 10px 20px;" +
    "-fx-cursor: hand;"
);

reviewButton.setOnAction(e -> {

    AdminLoanApplicationRecord selected =
        table.getSelectionModel().getSelectedItem();

    if (selected == null) {

        showMessage(
            "No Application Selected",
            "Please select a loan application from the table."
        );

        return;
    }

    new AdminApplicationReviewView().show(
    stage,
    username,
    selected.getApplicationId(),
    pendingOnly
);
});

        Button backButton = new Button("Back to Dashboard");

        backButton.setStyle(
            "-fx-background-color: #344E41;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8px;" +
            "-fx-padding: 10px 20px;" +
            "-fx-cursor: hand;"
        );

        backButton.setOnAction(e -> {
            new AdminDashboardView().show(stage, username);
        });

        HBox buttonBox = new HBox(15, reviewButton, backButton);
buttonBox.setAlignment(Pos.CENTER_LEFT);

VBox mainCard = new VBox(
    18,
    brand,
    heading,
    subtitle,
    table,
    buttonBox
);

        mainCard.setAlignment(Pos.CENTER_LEFT);
        mainCard.setPadding(new Insets(30));
        mainCard.setMaxWidth(1200);

        mainCard.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 18px;"
        );

        VBox root = new VBox(mainCard);

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        root.setStyle(
            "-fx-background-color: #F5F1E8;"
        );

        Scene scene = new Scene(root, 1250, 750);

        stage.setTitle(
            pendingOnly
                ? "Pending Loan Applications"
                : "All Loan Applications"
        );

        stage.setScene(scene);
        stage.show();
    }

    private void showMessage(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
