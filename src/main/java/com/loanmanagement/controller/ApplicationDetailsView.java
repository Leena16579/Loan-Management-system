package com.loanmanagement.controller;

import com.loanmanagement.dao.LoanDAO;
import com.loanmanagement.dao.LoanDetailsDAO;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.Map;

public class ApplicationDetailsView {

    public void show(Stage stage, String username, int applicationId) {

        LoanDAO loanDAO = new LoanDAO();
        LoanDetailsDAO detailsDAO = new LoanDetailsDAO();

        try {
            Map<String, Object> loan =
                    loanDAO.getApplicationDetails(applicationId, username);

            if (loan == null || loan.isEmpty()) {
                showAlert("Application not found.");
                return;
            }

            String loanType = loan.get("Loan Type").toString();

            Map<String, Object> category =
                    detailsDAO.getCategoryDetails(applicationId, loanType);

            VBox main = new VBox(18);
            main.setPadding(new Insets(25));
            main.setAlignment(Pos.TOP_CENTER);
            main.setStyle("-fx-background-color: #F7F7F0;");

            Label heading = new Label("Application Details");
            heading.setStyle(
                    "-fx-font-size: 25px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-text-fill: #344E41;"
            );

            Map<String, Object> generalDetails = new java.util.LinkedHashMap<>(loan);

           generalDetails.remove("Decision Note");
           generalDetails.remove("Moratorium (Months)");
           generalDetails.remove("Disbursement Date");
           generalDetails.remove("Repayment Start Date");
           generalDetails.remove("EMI Amount");

            VBox commonCard = createSection("General Information", generalDetails);
            VBox categoryCard = createSection("Loan Details", category);

            VBox processingCard = new VBox(12);
            processingCard.setPadding(new Insets(20));
            processingCard.setStyle(
                    "-fx-background-color: white;" +
                    "-fx-background-radius: 12;"
            );

            Label processingHeading = new Label("Processing Information");
            processingHeading.setStyle(
                    "-fx-font-size: 17px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-text-fill: #344E41;"
            );

            processingCard.getChildren().add(processingHeading);

            addIfAvailable(processingCard, "Decision Note", loan.get("Decision Note"));
            addIfAvailable(processingCard, "Moratorium (Months)", loan.get("Moratorium (Months)"));
            addIfAvailable(processingCard, "Disbursement Date", loan.get("Disbursement Date"));
            addIfAvailable(processingCard, "Repayment Start Date", loan.get("Repayment Start Date"));
            addIfAvailable(processingCard, "EMI Amount", loan.get("EMI Amount"));

            Button backButton = new Button("Back to My Applications");
            backButton.setStyle(
                    "-fx-background-color: #588157;" +
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;" +
                    "-fx-padding: 10 20;" +
                    "-fx-background-radius: 8;"
            );

            backButton.setOnAction(e ->
                    new MyApplicationsView().show(stage, username)
            );

            main.getChildren().addAll(
        heading,
        commonCard,
        categoryCard
);

String status = loan.get("Status").toString();

if (!status.equalsIgnoreCase("PENDING")) {
    main.getChildren().add(processingCard);
}

main.getChildren().add(backButton);

            ScrollPane scrollPane = new ScrollPane(main);
            scrollPane.setFitToWidth(true);
            scrollPane.setStyle("-fx-background: #F7F7F0;");

            Scene scene = new Scene(scrollPane, 1000, 700);
            stage.setTitle("Application Details");
            stage.setScene(scene);
            stage.show();

        } catch (SQLException | RuntimeException e) {
            showAlert("Unable to load application details: " + e.getMessage());
        }
    }

    private VBox createSection(String title, Map<String, Object> details) {

        VBox card = new VBox(12);
        card.setPadding(new Insets(20));
        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 12;"
        );

        Label heading = new Label(title);
        heading.setStyle(
                "-fx-font-size: 17px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #344E41;"
        );

        GridPane grid = new GridPane();
        grid.setHgap(35);
        grid.setVgap(12);

        int row = 0;

        for (Map.Entry<String, Object> entry : details.entrySet()) {

            Object value = entry.getValue();

            if (value == null || value.toString().trim().isEmpty()) {
                continue;
            }

            Label name = new Label(entry.getKey() + ":");
            name.setStyle("-fx-font-weight: bold; -fx-text-fill: #344E41;");

            Label data = new Label(value.toString());
            data.setStyle("-fx-text-fill: #555555;");

            grid.add(name, 0, row);
            grid.add(data, 1, row);

            row++;
        }

        card.getChildren().addAll(heading, grid);
        return card;
    }

    private void addIfAvailable(VBox card, String title, Object value) {

        if (value == null || value.toString().trim().isEmpty()) {
            return;
        }

        if (value instanceof Number && ((Number) value).doubleValue() == 0) {
            return;
        }

        Label detail = new Label(title + ": " + value);
        detail.setStyle("-fx-text-fill: #555555;");

        card.getChildren().add(detail);
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Application Details");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
