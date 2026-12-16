package com.loanmanagement.controller;

import com.loanmanagement.dao.RepaymentDAO;
import com.loanmanagement.model.CustomerRepaymentRecord;
import com.loanmanagement.model.CustomerLoanBalance;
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

public class CustomerRepaymentView {

    public void show(Stage stage, String username) {

        Label brand = new Label("LMS");

        brand.setStyle(
            "-fx-font-size: 22px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label heading = new Label("My Repayments");

        heading.setStyle(
            "-fx-font-size: 27px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label subtitle = new Label(
            "View your loan repayment history and payment details."
        );

        subtitle.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #788579;"
        );

        RepaymentDAO repaymentDAO = new RepaymentDAO();

        ArrayList<CustomerRepaymentRecord> records =
            new ArrayList<>();

        try {

            records = repaymentDAO.getCustomerRepayments(username);

        } catch (SQLException e) {

            showMessage(
                "Database Error",
                "Unable to load repayment records: " + e.getMessage()
            );
        }

        ArrayList<CustomerLoanBalance> balances =
            new ArrayList<>();

        try {

            balances =
                repaymentDAO.getCustomerLoanBalances(username);

        } catch (SQLException e) {

            showMessage(
                "Database Error",
                "Unable to load loan balances: " + e.getMessage()
            );
        }
        ArrayList<RepaymentScheduleRecord> scheduleRecords =
        new ArrayList<>();

try {

    scheduleRecords =
            repaymentDAO.getCustomerRepaymentSchedule(username);

} catch (SQLException e) {

    showMessage(
        "Database Error",
        "Unable to load repayment schedule: " + e.getMessage()
    );
}

        long totalEMI = 0;
        int totalInstallments = 0;
        int installmentsPaid = 0;
        int remainingInstallments = 0;
        long totalAmountPaid = 0;
        long remainingAmount = 0;

        for (CustomerLoanBalance balance : balances) {

            totalEMI += balance.getEmiAmount();

            totalInstallments += balance.getTotalInstallments();

            installmentsPaid += balance.getInstallmentsPaid();

            remainingInstallments +=
                balance.getRemainingInstallments();

            totalAmountPaid += balance.getTotalAmountPaid();

            remainingAmount += balance.getRemainingAmount();
        }

        VBox emiCard = createSummaryCard(
            "Monthly EMI",
            "Rs. " + String.format("%,d", totalEMI)
        );

        VBox totalInstallmentsCard = createSummaryCard(
            "Total Installments",
            String.valueOf(totalInstallments)
        );

        VBox paidCard = createSummaryCard(
            "Installments Paid",
            String.valueOf(installmentsPaid)
        );

        VBox remainingInstallmentsCard = createSummaryCard(
            "Remaining Installments",
            String.valueOf(remainingInstallments)
        );

        VBox paidAmountCard = createSummaryCard(
            "Total Amount Paid",
            "Rs. " + String.format("%,d", totalAmountPaid)
        );

        VBox remainingAmountCard = createSummaryCard(
            "Remaining Repayment",
            "Rs. " + String.format("%,d", remainingAmount)
        );

        GridPane summaryGrid = new GridPane();

        summaryGrid.setHgap(15);
        summaryGrid.setVgap(15);

        summaryGrid.add(emiCard, 0, 0);
        summaryGrid.add(totalInstallmentsCard, 1, 0);
        summaryGrid.add(paidCard, 2, 0);

        summaryGrid.add(remainingInstallmentsCard, 0, 1);
        summaryGrid.add(paidAmountCard, 1, 1);
        summaryGrid.add(remainingAmountCard, 2, 1);

        ColumnConstraints col1 = new ColumnConstraints();
        ColumnConstraints col2 = new ColumnConstraints();
        ColumnConstraints col3 = new ColumnConstraints();

        col1.setPercentWidth(33.33);
        col2.setPercentWidth(33.33);
        col3.setPercentWidth(33.34);

        summaryGrid.getColumnConstraints().add(col1);
        summaryGrid.getColumnConstraints().add(col2);
        summaryGrid.getColumnConstraints().add(col3);

        Label balanceHeading = new Label(
            "Loan-wise Balance Details"
        );

        balanceHeading.setStyle(
            "-fx-font-size: 21px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        TableView<CustomerLoanBalance> balanceTable =
            new TableView<>();

        TableColumn<CustomerLoanBalance, Integer> appIdColumn =
            new TableColumn<>("Application ID");

        appIdColumn.setCellValueFactory(
            new PropertyValueFactory<>("applicationId")
        );

        TableColumn<CustomerLoanBalance, String> balanceLoanTypeColumn =
            new TableColumn<>("Loan Type");

        balanceLoanTypeColumn.setCellValueFactory(
            new PropertyValueFactory<>("loanType")
        );

        TableColumn<CustomerLoanBalance, Long> emiColumn =
            new TableColumn<>("Monthly EMI");

        emiColumn.setCellValueFactory(
            new PropertyValueFactory<>("emiAmount")
        );

        TableColumn<CustomerLoanBalance, Integer> totalColumn =
            new TableColumn<>("Total Installments");

        totalColumn.setCellValueFactory(
            new PropertyValueFactory<>("totalInstallments")
        );

        TableColumn<CustomerLoanBalance, Integer> paidColumn =
            new TableColumn<>("Paid");

        paidColumn.setCellValueFactory(
            new PropertyValueFactory<>("installmentsPaid")
        );

        TableColumn<CustomerLoanBalance, Integer> remainingColumn =
            new TableColumn<>("Remaining");

        remainingColumn.setCellValueFactory(
            new PropertyValueFactory<>("remainingInstallments")
        );

        TableColumn<CustomerLoanBalance, Long> amountPaidColumn =
            new TableColumn<>("Amount Paid");

        amountPaidColumn.setCellValueFactory(
            new PropertyValueFactory<>("totalAmountPaid")
        );

        TableColumn<CustomerLoanBalance, Long> balanceColumn =
            new TableColumn<>("Outstanding Amount");

        balanceColumn.setCellValueFactory(
            new PropertyValueFactory<>("remainingAmount")
        );

        balanceTable.getColumns().add(appIdColumn);
        balanceTable.getColumns().add(balanceLoanTypeColumn);
        balanceTable.getColumns().add(emiColumn);
        balanceTable.getColumns().add(totalColumn);
        balanceTable.getColumns().add(paidColumn);
        balanceTable.getColumns().add(remainingColumn);
        balanceTable.getColumns().add(amountPaidColumn);
        balanceTable.getColumns().add(balanceColumn);

        balanceTable.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN
        );

        balanceTable.setPrefHeight(220);

        balanceTable.setItems(
            FXCollections.observableArrayList(balances)
        );

        if (balances.isEmpty()) {
            balanceTable.setPlaceholder(
                new Label("No approved loans available.")
            );
        }
        
Label scheduleHeading = new Label("Repayment Schedule");

scheduleHeading.setStyle(
    "-fx-font-size: 21px;" +
    "-fx-font-weight: bold;" +
    "-fx-text-fill: #344E41;"
);

TableView<RepaymentScheduleRecord> scheduleTable =
        new TableView<>();

TableColumn<RepaymentScheduleRecord, Integer> scheduleAppIdColumn =
        new TableColumn<>("Application ID");

scheduleAppIdColumn.setCellValueFactory(
    new PropertyValueFactory<>("applicationId")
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
scheduleTable.getColumns().add(scheduleLoanTypeColumn);
scheduleTable.getColumns().add(scheduleInstallmentColumn);
scheduleTable.getColumns().add(scheduleDueDateColumn);
scheduleTable.getColumns().add(scheduleEMIColumn);
scheduleTable.getColumns().add(scheduleStatusColumn);
scheduleTable.getColumns().add(schedulePaymentDateColumn);

scheduleTable.setColumnResizePolicy(
    TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN
);

scheduleTable.setPrefHeight(350);

scheduleTable.setItems(
    FXCollections.observableArrayList(scheduleRecords)
);

if (scheduleRecords.isEmpty()) {
    scheduleTable.setPlaceholder(
        new Label("No repayment schedule available.")
    );
}

scheduleTable.setStyle(
    "-fx-background-color: white;" +
    "-fx-border-color: #E5E0D5;" +
    "-fx-border-radius: 8px;"
);

        Label historyHeading = new Label("Repayment History");

        historyHeading.setStyle(
            "-fx-font-size: 21px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        TableView<CustomerRepaymentRecord> table =
            new TableView<>();

        TableColumn<CustomerRepaymentRecord, Integer> repaymentIdColumn =
            new TableColumn<>("Repayment ID");

        repaymentIdColumn.setCellValueFactory(
            new PropertyValueFactory<>("repaymentId")
        );

        TableColumn<CustomerRepaymentRecord, Integer> applicationIdColumn =
            new TableColumn<>("Application ID");

        applicationIdColumn.setCellValueFactory(
            new PropertyValueFactory<>("applicationId")
        );

        TableColumn<CustomerRepaymentRecord, String> loanTypeColumn =
            new TableColumn<>("Loan Type");

        loanTypeColumn.setCellValueFactory(
            new PropertyValueFactory<>("loanType")
        );

        TableColumn<CustomerRepaymentRecord, Integer> installmentColumn =
            new TableColumn<>("Installment");

        installmentColumn.setCellValueFactory(
            new PropertyValueFactory<>("installmentNumber")
        );

        TableColumn<CustomerRepaymentRecord, String> dueDateColumn =
            new TableColumn<>("Due Date");

        dueDateColumn.setCellValueFactory(
            new PropertyValueFactory<>("dueDate")
        );

        TableColumn<CustomerRepaymentRecord, Long> amountColumn =
            new TableColumn<>("Amount Paid");

        amountColumn.setCellValueFactory(
            new PropertyValueFactory<>("amountPaid")
        );

        TableColumn<CustomerRepaymentRecord, String> paymentDateColumn =
            new TableColumn<>("Payment Date");

        paymentDateColumn.setCellValueFactory(
            new PropertyValueFactory<>("paymentDate")
        );

        TableColumn<CustomerRepaymentRecord, String> modeColumn =
            new TableColumn<>("Payment Mode");

        modeColumn.setCellValueFactory(
            new PropertyValueFactory<>("paymentMode")
        );

        TableColumn<CustomerRepaymentRecord, String> referenceColumn =
            new TableColumn<>("Reference Note");

        referenceColumn.setCellValueFactory(
            new PropertyValueFactory<>("referenceNote")
        );

        table.getColumns().add(repaymentIdColumn);
        table.getColumns().add(applicationIdColumn);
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

        table.setPrefHeight(350);

        table.setItems(
            FXCollections.observableArrayList(records)
        );

        if (records.isEmpty()) {
            table.setPlaceholder(
                new Label("You have no repayment records yet.")
            );
        }

        table.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #E5E0D5;" +
            "-fx-border-radius: 8px;"
        );

        balanceTable.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #E5E0D5;" +
            "-fx-border-radius: 8px;"
        );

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
            new CustomerDashboardView().show(
                stage, username, "CUSTOMER"
            )
        );

        VBox mainCard = new VBox(
    18,
    brand,
    heading,
    subtitle,
    new Label("Repayment Summary"),
    summaryGrid,
    balanceHeading,
    balanceTable,
    scheduleHeading,
    scheduleTable,
    historyHeading,
    table,
    backButton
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

        ScrollPane scrollPane = new ScrollPane(root);

        scrollPane.setFitToWidth(true);

        scrollPane.setStyle(
            "-fx-background: #F5F1E8;"
        );

        Scene scene = new Scene(scrollPane, 1250, 750);

        stage.setTitle("My Repayments");
        stage.setScene(scene);
        stage.show();
    }

    private VBox createSummaryCard(String title, String value) {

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
        card.setMinWidth(180);
        card.setMinHeight(100);

        card.setStyle(
            "-fx-background-color: #F9F8F3;" +
            "-fx-background-radius: 12px;" +
            "-fx-border-color: #E5E0D5;" +
            "-fx-border-radius: 12px;"
        );

        return card;
    }

    private void showMessage(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
