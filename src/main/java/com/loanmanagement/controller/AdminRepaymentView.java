
package com.loanmanagement.controller;

import com.loanmanagement.dao.RepaymentDAO;
import com.loanmanagement.model.AdminRepaymentRecord;
import com.loanmanagement.model.RepaymentScheduleRecord;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.ArrayList;

public class AdminRepaymentView {

    public void show(Stage stage, String username) {

        Label brand = new Label("LMS");
        brand.setStyle(
            "-fx-font-size: 22px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #C6A969;"
        );

        Label heading = new Label("Repayment Management");
        heading.setStyle(
            "-fx-font-size: 27px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label subtitle = new Label(
            "Monitor repayment schedules and payment transactions of all customers."
        );
        subtitle.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #788579;"
        );

        RepaymentDAO repaymentDAO = new RepaymentDAO();

        // ---------------- REPAYMENT SUMMARY ----------------

        long[] summary = {0, 0, 0, 0};

        try {
            summary = repaymentDAO.getRepaymentSummaryForAdmin();
        } catch (SQLException e) {
            showMessage(
                Alert.AlertType.ERROR,
                "Database Error",
                "Unable to load repayment summary: " + e.getMessage()
            );
        }

        VBox totalRepaymentsCard = createSummaryCard(
            "Total Repayments",
            String.valueOf(summary[0])
        );

        VBox totalCollectedCard = createSummaryCard(
            "Total Amount Collected",
            "Rs. " + String.format("%,d", summary[1])
        );

        VBox loansCard = createSummaryCard(
            "Loans with Repayments",
            String.valueOf(summary[2])
        );

        VBox averagePaymentCard = createSummaryCard(
            "Average Payment",
            "Rs. " + String.format("%,d", summary[3])
        );

        HBox summaryCards = new HBox(
            18,
            totalRepaymentsCard,
            totalCollectedCard,
            loansCard,
            averagePaymentCard
        );

        summaryCards.setAlignment(Pos.CENTER_LEFT);

        // ---------------- REPAYMENT SCHEDULE ----------------

        Label scheduleHeading =
            createSectionHeading("Repayment Schedule");

        TableView<RepaymentScheduleRecord> scheduleTable =
            new TableView<>();

        TableColumn<RepaymentScheduleRecord, Integer> scheduleAppIdColumn =
            new TableColumn<>("Application ID");

        scheduleAppIdColumn.setCellValueFactory(
            new PropertyValueFactory<>("applicationId")
        );

        TableColumn<RepaymentScheduleRecord, String> scheduleCustomerColumn =
            new TableColumn<>("Customer Name");

        scheduleCustomerColumn.setCellValueFactory(
            new PropertyValueFactory<>("customerName")
        );

        TableColumn<RepaymentScheduleRecord, String> scheduleLoanTypeColumn =
            new TableColumn<>("Loan Type");

        scheduleLoanTypeColumn.setCellValueFactory(
            new PropertyValueFactory<>("loanType")
        );

        TableColumn<RepaymentScheduleRecord, Integer> scheduleInstallmentColumn =
            new TableColumn<>("Installment");

        scheduleInstallmentColumn.setCellValueFactory(
            new PropertyValueFactory<>("installmentNumber")
        );

        TableColumn<RepaymentScheduleRecord, String> scheduleDueDateColumn =
            new TableColumn<>("Due Date");

        scheduleDueDateColumn.setCellValueFactory(
            new PropertyValueFactory<>("dueDate")
        );

        TableColumn<RepaymentScheduleRecord, Long> scheduleEMIColumn =
            new TableColumn<>("EMI Amount");

        scheduleEMIColumn.setCellValueFactory(
            new PropertyValueFactory<>("emiAmount")
        );

        TableColumn<RepaymentScheduleRecord, String> scheduleStatusColumn =
            new TableColumn<>("Status");

        scheduleStatusColumn.setCellValueFactory(
            new PropertyValueFactory<>("status")
        );

        TableColumn<RepaymentScheduleRecord, String> schedulePaymentDateColumn =
            new TableColumn<>("Payment Date");

        schedulePaymentDateColumn.setCellValueFactory(
            new PropertyValueFactory<>("paymentDate")
        );

        scheduleTable.getColumns().add(scheduleAppIdColumn);
scheduleTable.getColumns().add(scheduleCustomerColumn);
scheduleTable.getColumns().add(scheduleLoanTypeColumn);
scheduleTable.getColumns().add(scheduleInstallmentColumn);
scheduleTable.getColumns().add(scheduleDueDateColumn);
scheduleTable.getColumns().add(scheduleEMIColumn);
scheduleTable.getColumns().add(scheduleStatusColumn);
scheduleTable.getColumns().add(schedulePaymentDateColumn);

        scheduleTable.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN
        );

        scheduleTable.setPrefHeight(400);

        scheduleTable.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #E5E0D5;" +
            "-fx-border-radius: 8px;"
        );

        try {

            ArrayList<RepaymentScheduleRecord> scheduleRecords =
                repaymentDAO.getAllRepaymentSchedulesForAdmin();

            scheduleTable.setItems(
                FXCollections.observableArrayList(scheduleRecords)
            );

            if (scheduleRecords.isEmpty()) {
                scheduleTable.setPlaceholder(
                    new Label("No repayment schedules available.")
                );
            }

        } catch (SQLException e) {

            showMessage(
                Alert.AlertType.ERROR,
                "Database Error",
                "Unable to load repayment schedules: " + e.getMessage()
            );
        }

        // ---------------- ACTUAL REPAYMENT HISTORY ----------------

        Label historyHeading =
            createSectionHeading("Repayment History");

        TableView<AdminRepaymentRecord> table =
            new TableView<>();

        TableColumn<AdminRepaymentRecord, Integer> repaymentIdColumn =
            new TableColumn<>("Repayment ID");

        repaymentIdColumn.setCellValueFactory(
            new PropertyValueFactory<>("repaymentId")
        );

        TableColumn<AdminRepaymentRecord, Integer> applicationIdColumn =
            new TableColumn<>("Application ID");

        applicationIdColumn.setCellValueFactory(
            new PropertyValueFactory<>("applicationId")
        );

        TableColumn<AdminRepaymentRecord, String> customerColumn =
            new TableColumn<>("Customer Name");

        customerColumn.setCellValueFactory(
            new PropertyValueFactory<>("customerName")
        );

        TableColumn<AdminRepaymentRecord, String> loanTypeColumn =
            new TableColumn<>("Loan Type");

        loanTypeColumn.setCellValueFactory(
            new PropertyValueFactory<>("loanType")
        );

        TableColumn<AdminRepaymentRecord, Integer> installmentColumn =
            new TableColumn<>("Installment");

        installmentColumn.setCellValueFactory(
            new PropertyValueFactory<>("installmentNumber")
        );

        TableColumn<AdminRepaymentRecord, String> dueDateColumn =
            new TableColumn<>("Due Date");

        dueDateColumn.setCellValueFactory(
            new PropertyValueFactory<>("dueDate")
        );

        TableColumn<AdminRepaymentRecord, Long> amountColumn =
            new TableColumn<>("Amount Paid");

        amountColumn.setCellValueFactory(
            new PropertyValueFactory<>("amountPaid")
        );

        TableColumn<AdminRepaymentRecord, String> paymentDateColumn =
            new TableColumn<>("Payment Date");

        paymentDateColumn.setCellValueFactory(
            new PropertyValueFactory<>("paymentDate")
        );

        TableColumn<AdminRepaymentRecord, String> modeColumn =
            new TableColumn<>("Payment Mode");

        modeColumn.setCellValueFactory(
            new PropertyValueFactory<>("paymentMode")
        );

        TableColumn<AdminRepaymentRecord, String> referenceColumn =
            new TableColumn<>("Reference Note");

        referenceColumn.setCellValueFactory(
            new PropertyValueFactory<>("referenceNote")
        );

        table.getColumns().add(repaymentIdColumn);
table.getColumns().add(applicationIdColumn);
table.getColumns().add(customerColumn);
table.getColumns().add(loanTypeColumn);
table.getColumns().add(installmentColumn);
table.getColumns().add(dueDateColumn);
table.getColumns().add(amountColumn);
table.getColumns().add(paymentDateColumn);
table.getColumns().add(modeColumn);
table.getColumns().add(referenceColumn);

        table.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN
        );

        table.setPrefHeight(400);

        table.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #E5E0D5;" +
            "-fx-border-radius: 8px;"
        );

        try {

            ArrayList<AdminRepaymentRecord> records =
                repaymentDAO.getAllRepaymentsForAdmin();

            table.setItems(
                FXCollections.observableArrayList(records)
            );

            if (records.isEmpty()) {
                table.setPlaceholder(
                    new Label("No repayment transactions recorded yet.")
                );
            }

        } catch (SQLException e) {

            showMessage(
                Alert.AlertType.ERROR,
                "Database Error",
                "Unable to load repayment records: " + e.getMessage()
            );
        }

        // ---------------- BACK BUTTON ----------------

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

        backButton.setOnAction(e ->
            new AdminDashboardView().show(stage, username)
        );

        // ---------------- MAIN LAYOUT ----------------

        VBox mainCard = new VBox(
            20,
            brand,
            heading,
            subtitle,
            new Label("Repayment Summary"),
            summaryCards,
            scheduleHeading,
            scheduleTable,
            historyHeading,
            table,
            backButton
        );

        mainCard.setAlignment(Pos.CENTER_LEFT);
        mainCard.setPadding(new Insets(30));
        mainCard.setMaxWidth(1250);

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

        ScrollPane scrollPane = new ScrollPane(root);

        scrollPane.setFitToWidth(true);

        scrollPane.setStyle(
            "-fx-background: #F5F1E8;" +
            "-fx-background-color: #F5F1E8;"
        );

        Scene scene = new Scene(scrollPane, 1250, 800);

        stage.setTitle("Admin - Repayment Management");
        stage.setScene(scene);
        stage.show();
    }

    // ---------------- SECTION HEADING ----------------

    private Label createSectionHeading(String text) {

        Label heading = new Label(text);

        heading.setStyle(
            "-fx-font-size: 20px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        return heading;
    }

    // ---------------- ALERT MESSAGE ----------------

    private void showMessage(
            Alert.AlertType type,
            String title,
            String message) {

        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    // ---------------- SUMMARY CARD ----------------

    private VBox createSummaryCard(
            String title,
            String value) {

        Label titleLabel = new Label(title);

        titleLabel.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-text-fill: #788579;"
        );

        Label valueLabel = new Label(value);

        valueLabel.setStyle(
            "-fx-font-size: 22px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        VBox card = new VBox(
            12,
            titleLabel,
            valueLabel
        );

        card.setPadding(new Insets(18));
        card.setPrefWidth(260);
        card.setPrefHeight(100);
        card.setAlignment(Pos.CENTER_LEFT);

        card.setStyle(
            "-fx-background-color: #F9F8F3;" +
            "-fx-background-radius: 12px;" +
            "-fx-border-color: #E5E0D5;" +
            "-fx-border-radius: 12px;"
        );

        return card;
    }
}
