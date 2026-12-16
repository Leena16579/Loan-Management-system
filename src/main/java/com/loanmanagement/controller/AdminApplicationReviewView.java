package com.loanmanagement.controller;

import com.loanmanagement.dao.LoanDAO;
import com.loanmanagement.dao.LoanDetailsDAO;
import com.loanmanagement.service.LoanProcessingService;
import com.loanmanagement.service.MoratoriumCalculator;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.Map;

public class AdminApplicationReviewView {

    private final String GREEN = "#557C63";
    private final String IVORY = "#F7F5EF";
    private final String DARK = "#34483B";

    public void show(
            Stage stage,
            String username,
            int applicationId,
            boolean pendingOnly) {

        LoanDAO loanDAO = new LoanDAO();
        LoanDetailsDAO detailsDAO = new LoanDetailsDAO();

        Map<String, Object> application;
        Map<String, Object> categoryDetails;

        try {

            application =
                loanDAO.getApplicationDetailsForAdmin(applicationId);

            if (application == null || application.isEmpty()) {
                showMessage("Application not found.");
                return;
            }

            String loanType =
                application.get("Loan Type").toString();

            categoryDetails =
                detailsDAO.getCategoryDetails(applicationId, loanType);

        } catch (Exception e) {

            e.printStackTrace();
            showMessage("Unable to load application details.");
            return;
        }

        String status = String.valueOf(application.get("Status"));

        boolean isPending = "PENDING".equalsIgnoreCase(status);

        Label heading = new Label("Review Loan Application");

        heading.setStyle(
            "-fx-font-size: 25px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: " + DARK + ";"
        );

        Label subtitle = new Label(
            "Application ID: " + applicationId
        );

        subtitle.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #777777;"
        );

        VBox generalCard = createDetailsCard(
            "General Information", application
        );

        VBox categoryCard = createDetailsCard(
            "Loan Category Details", categoryDetails
        );

        Label decisionHeading = new Label("Admin Decision");

        decisionHeading.setStyle(
            "-fx-font-size: 20px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: " + GREEN + ";"
        );

        DatePicker disbursementDatePicker = new DatePicker();

        disbursementDatePicker.setValue(LocalDate.now());

        disbursementDatePicker.setPromptText(
            "Select disbursement date"
        );

        TextArea decisionNote = new TextArea();

        decisionNote.setPromptText(
            "Enter rejection reason / decision note"
        );

        decisionNote.setPrefRowCount(3);
        decisionNote.setWrapText(true);

        Button approveButton = new Button("Approve Application");

        Button rejectButton = new Button("Reject Application");

        approveButton.setStyle(
            "-fx-background-color: " + GREEN + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 11 20;" +
            "-fx-background-radius: 8;"
        );

        rejectButton.setStyle(
            "-fx-background-color: #B85C5C;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 11 20;" +
            "-fx-background-radius: 8;"
        );

        approveButton.setDisable(!isPending);
        rejectButton.setDisable(!isPending);

        approveButton.setOnAction(e -> {

            LocalDate disbursementDate =
                disbursementDatePicker.getValue();

            if (disbursementDate == null) {

                showMessage("Please select a disbursement date.");
                return;
            }

            Alert confirmation = new Alert(
                Alert.AlertType.CONFIRMATION
            );

            confirmation.setTitle("Confirm Approval");

            confirmation.setHeaderText(
                "Approve this loan application?"
            );

            confirmation.setContentText(
                "The system will calculate the EMI and moratorium period."
            );

            if (confirmation.showAndWait().orElse(ButtonType.CANCEL)
                    == ButtonType.OK) {

                try {

                    String loanType =
                        application.get("Loan Type").toString();

                    long amount = Math.round(
                        Double.parseDouble(
                            application.get("Requested Amount").toString()
                        )
                    );

                    int moratoriumMonths =
                        MoratoriumCalculator.calculateMoratorium(
                            loanType, amount
                        );

                    String result =
                        LoanProcessingService.processLoan(
                            applicationId,
                            disbursementDate,
                            moratoriumMonths
                        );

                    showMessage(result);

                    if (result.startsWith(
                            "Loan approved successfully!")) {

                        returnToApplicationList(
                            stage, username, pendingOnly
                        );
                    }

                } catch (Exception ex) {

                    ex.printStackTrace();

                    showMessage(
                        "Approval failed: " + ex.getMessage()
                    );
                }
            }
        });

        rejectButton.setOnAction(e -> {

            String note = decisionNote.getText().trim();

            if (note.isEmpty()) {

                showMessage(
                    "Please enter a reason for rejection."
                );

                return;
            }

            Alert confirmation = new Alert(
                Alert.AlertType.CONFIRMATION
            );

            confirmation.setTitle("Confirm Rejection");

            confirmation.setHeaderText(
                "Reject this loan application?"
            );

            confirmation.setContentText(
                "The application will be marked as REJECTED."
            );

            if (confirmation.showAndWait().orElse(ButtonType.CANCEL)
                    == ButtonType.OK) {

                try {

                    boolean rejected =
                        loanDAO.rejectLoanApplication(
                            applicationId, note
                        );

                    if (rejected) {

                        showMessage(
                            "Loan application rejected successfully!"
                        );

                        returnToApplicationList(
                            stage, username, pendingOnly
                        );

                    } else {

                        showMessage(
                            "Application could not be rejected. " +
                            "It may no longer be pending."
                        );
                    }

                } catch (Exception ex) {

                    ex.printStackTrace();

                    showMessage(
                        "Rejection failed: " + ex.getMessage()
                    );
                }
            }
        });

        Button backButton = new Button("Back to Applications");

        backButton.setStyle(
            "-fx-background-color: #E5E8E1;" +
            "-fx-text-fill: " + DARK + ";" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 10 18;" +
            "-fx-background-radius: 8;"
        );

        backButton.setOnAction(e ->
            returnToApplicationList(stage, username, pendingOnly)
        );

        VBox decisionCard = new VBox(
            12,
            decisionHeading,
            new Label("Disbursement Date:"),
            disbursementDatePicker,
            new Label("Decision Note (required for rejection):"),
            decisionNote,
            new HBox(15, approveButton, rejectButton)
        );

        decisionCard.setPadding(new Insets(20));
        decisionCard.setMaxWidth(850);

        decisionCard.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #E0E5DE;" +
            "-fx-border-radius: 12;"
        );

        VBox content = new VBox(
            18,
            heading,
            subtitle,
            generalCard,
            categoryCard,
            decisionCard,
            backButton
        );

        content.setPadding(new Insets(30));
        content.setAlignment(Pos.TOP_CENTER);

        content.setStyle(
            "-fx-background-color: " + IVORY + ";"
        );

        ScrollPane scrollPane = new ScrollPane(content);

        scrollPane.setFitToWidth(true);

        scrollPane.setStyle(
            "-fx-background: " + IVORY + ";"
        );

        Scene scene = new Scene(scrollPane, 1000, 750);

        stage.setTitle(
            "Loan Management System - Review Application"
        );

        stage.setScene(scene);
        stage.show();
    }

    private void returnToApplicationList(
            Stage stage,
            String username,
            boolean pendingOnly) {

        AdminApplicationsView applicationsView =
            new AdminApplicationsView();

        if (pendingOnly) {

            applicationsView.showPending(stage, username);

        } else {

            applicationsView.show(stage, username);
        }
    }

    private VBox createDetailsCard(
            String title,
            Map<String, Object> details) {

        Label heading = new Label(title);

        heading.setStyle(
            "-fx-font-size: 18px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: " + GREEN + ";"
        );

        VBox card = new VBox(12);

        card.setPadding(new Insets(20));
        card.setMaxWidth(850);

        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #E0E5DE;" +
            "-fx-border-radius: 12;"
        );

        card.getChildren().add(heading);

        if (details != null) {

            for (Map.Entry<String, Object> entry :
                    details.entrySet()) {

                HBox row = new HBox(15);

                row.setAlignment(Pos.CENTER_LEFT);

                Label key = new Label(entry.getKey() + ":");

                key.setPrefWidth(230);

                key.setStyle(
                    "-fx-font-weight: bold;" +
                    "-fx-text-fill: " + DARK + ";"
                );

                Label value = new Label(
                    entry.getValue() == null
                        ? "Not available"
                        : entry.getValue().toString()
                );

                value.setWrapText(true);

                value.setStyle(
                    "-fx-text-fill: #555555;"
                );

                row.getChildren().addAll(key, value);

                card.getChildren().add(row);
            }
        }

        return card;
    }

    private void showMessage(String message) {

        Alert alert = new Alert(
            Alert.AlertType.INFORMATION
        );

        alert.setTitle("Loan Management System");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
