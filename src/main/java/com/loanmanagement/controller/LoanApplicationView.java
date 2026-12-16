package com.loanmanagement.controller;

import com.loanmanagement.dao.LoanDAO;
import com.loanmanagement.dao.LoanDetailsDAO;
import com.loanmanagement.util.DatabaseManager;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Pos;
import javafx.geometry.Insets;

public class LoanApplicationView {

    private final String FIELD_STYLE =
        "-fx-background-color: #F5F7F2;" +
        "-fx-border-color: #D4DDD0;" +
        "-fx-border-radius: 7px;" +
        "-fx-background-radius: 7px;" +
        "-fx-padding: 10px;" +
        "-fx-font-size: 13px;";

    private final LoanDAO loanDAO = new LoanDAO();

    private final LoanDetailsDAO loanDetailsDAO =
            new LoanDetailsDAO();

    public void show(Stage stage, String username) {

        Label brand = new Label("LMS");

        brand.setStyle(
            "-fx-font-size: 20px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #C6A969;"
        );

        Label heading = new Label("Apply for a Loan");

        heading.setStyle(
            "-fx-font-size: 28px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label subtitle = new Label(
            "Enter your loan details to get started."
        );

        subtitle.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #788579;"
        );

        ComboBox<String> loanTypeBox = new ComboBox<>();

        loanTypeBox.getItems().addAll(
            "Agricultural Loan",
            "Home Loan",
            "Student Loan",
            "Gold Loan"
        );

        loanTypeBox.setPromptText("Select loan category");
        loanTypeBox.setMaxWidth(Double.MAX_VALUE);
        loanTypeBox.setPrefHeight(42);
        loanTypeBox.setStyle(FIELD_STYLE);

        TextField amountField = new TextField();
        amountField.setPromptText("Enter requested loan amount");

        TextField tenureField = new TextField();
        tenureField.setPromptText("Enter tenure in months");

        TextArea purposeField = new TextArea();

        purposeField.setPromptText(
            "Explain the purpose of your loan"
        );

        purposeField.setPrefRowCount(3);
        purposeField.setWrapText(true);

        amountField.setStyle(FIELD_STYLE);
        tenureField.setStyle(FIELD_STYLE);
        purposeField.setStyle(FIELD_STYLE);

        GridPane categoryFields = new GridPane();

        Map<String, TextField> categoryInputs =
            new HashMap<>();

        categoryFields.setHgap(20);
        categoryFields.setVgap(15);
        categoryFields.setMaxWidth(Double.MAX_VALUE);

        ColumnConstraints categoryColumn1 =
            new ColumnConstraints();

        ColumnConstraints categoryColumn2 =
            new ColumnConstraints();

        categoryColumn1.setPercentWidth(50);
        categoryColumn2.setPercentWidth(50);

        categoryColumn1.setHgrow(Priority.ALWAYS);
        categoryColumn2.setHgrow(Priority.ALWAYS);

        categoryFields.getColumnConstraints().addAll(
            categoryColumn1,
            categoryColumn2
        );

        loanTypeBox.setOnAction(e -> {

            categoryFields.getChildren().clear();
            categoryInputs.clear();

            String selectedType = loanTypeBox.getValue();

            if (selectedType == null) {
                return;
            }

            switch (selectedType) {

                case "Agricultural Loan":

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Land Ownership"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Land Area (Acres)"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Crop Type"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Farming Purpose"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Farming Season"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Estimated Annual Income"
                    );

                    break;

                case "Home Loan":

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Property Address"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Property Value"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Down Payment"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Employment Type"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Monthly Income"
                    );

                    break;

                case "Student Loan":

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Institution Name"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Course Name"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Course Duration (Years)"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Academic Year"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Tuition Fee"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Other Education Expenses"
                    );

                    break;

                case "Gold Loan":

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Gold Description"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Gross Weight (Grams)"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Purity"
                    );

                    addCategoryField(
                        categoryFields, categoryInputs,
                        "Assessed Value"
                    );

                    break;
            }
        });

        GridPane form = new GridPane();

        form.setHgap(20);
        form.setVgap(18);
        form.setMaxWidth(Double.MAX_VALUE);

        addField(
            form, "Loan Category",
            loanTypeBox, 0, 0
        );

        addField(
            form, "Requested Amount (Rs.)",
            amountField, 0, 1
        );

        addField(
            form, "Loan Tenure (Months)",
            tenureField, 0, 2
        );

        addField(
            form, "Loan Purpose",
            purposeField, 0, 3
        );

        ColumnConstraints formColumn =
            new ColumnConstraints();

        formColumn.setPercentWidth(100);
        formColumn.setHgrow(Priority.ALWAYS);

        form.getColumnConstraints().add(formColumn);

        Label additionalHeading =
            new Label("Additional Loan Details");

        additionalHeading.setStyle(
            "-fx-font-size: 17px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        VBox additionalSection = new VBox(
            12,
            additionalHeading,
            categoryFields
        );

        form.add(additionalSection, 0, 4);

        Button continueButton = new Button("Continue");

        continueButton.setMaxWidth(Double.MAX_VALUE);
        continueButton.setPrefHeight(43);

        continueButton.setStyle(
            "-fx-background-color: #344E41;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 15px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8px;" +
            "-fx-cursor: hand;"
        );

        continueButton.setOnAction(e -> {

            String selectedType = loanTypeBox.getValue();

            if (selectedType == null ||
                amountField.getText().trim().isEmpty() ||
                tenureField.getText().trim().isEmpty() ||
                purposeField.getText().trim().isEmpty()) {

                showMessage(
                    "Please fill in all the common loan fields.",
                    stage
                );

                return;
            }

            for (Map.Entry<String, TextField> entry :
                    categoryInputs.entrySet()) {

                String fieldName = entry.getKey();

                String value = entry.getValue()
                                    .getText().trim();

                if (value.isEmpty()) {

                    showMessage(
                        "Please enter " + fieldName + ".",
                        stage
                    );

                    return;
                }

                if (isNumericField(fieldName)) {

                    try {

                        double number = Double.parseDouble(value);

                        if (!Double.isFinite(number)) {
                            throw new NumberFormatException();
                        }

                        if (fieldName.equals("Down Payment") ||
                            fieldName.equals(
                                "Other Education Expenses")) {

                            if (number < 0) {
                                showMessage(
                                    fieldName + " cannot be negative.",
                                    stage
                                );
                                return;
                            }

                        } else if (number <= 0) {

                            showMessage(
                                fieldName +
                                " must be greater than zero.",
                                stage
                            );

                            return;
                        }

                        if (isWholeNumberField(fieldName)) {
                            Long.parseLong(value);
                        }

                    } catch (NumberFormatException ex) {

                        showMessage(
                            "Please enter a valid numeric value for "
                            + fieldName + ".",
                            stage
                        );

                        return;
                    }
                }
            }

            try {

                long amount = Long.parseLong(
                    amountField.getText().trim()
                );

                int tenure = Integer.parseInt(
                    tenureField.getText().trim()
                );

                if (amount <= 0 || tenure <= 0) {

                    showMessage(
                        "Amount and tenure must be greater than zero.",
                        stage
                    );

                    return;
                }

                int applicationId = saveLoanApplication(
                    username,
                    selectedType,
                    amount,
                    tenure,
                    purposeField.getText().trim(),
                    categoryInputs
                );

                showMessage(
                    "Loan application submitted successfully!\n\n"
                    + "Application ID: " + applicationId
                    + "\nStatus: PENDING",
                    stage
                );

                new CustomerDashboardView().show(
                    stage, username, "CUSTOMER"
                );

            } catch (NumberFormatException ex) {

                showMessage(
                    "Please enter valid whole-number values "
                    + "for loan amount and tenure.",
                    stage
                );

            } catch (SQLException ex) {

                showMessage(
                    "Unable to save loan application.\n"
                    + ex.getMessage(),
                    stage
                );

                ex.printStackTrace();
            }
        });

        Button backButton = new Button("Back to Dashboard");

        backButton.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #526B58;" +
            "-fx-font-size: 13px;" +
            "-fx-cursor: hand;"
        );

        backButton.setOnAction(e -> {

            new CustomerDashboardView().show(
                stage, username, "CUSTOMER"
            );
        });

        VBox card = new VBox(
            18,
            brand,
            heading,
            subtitle,
            form,
            continueButton,
            backButton
        );

        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(
            new Insets(35, 45, 35, 45)
        );

        card.setMaxWidth(850);

        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 18px;"
        );

        VBox root = new VBox(card);

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));

        root.setStyle(
            "-fx-background-color: #F5F1E8;"
        );

        ScrollPane scrollPane = new ScrollPane(root);

        scrollPane.setFitToWidth(true);

        scrollPane.setStyle(
            "-fx-background: #F5F1E8;" +
            "-fx-background-color: #F5F1E8;"
        );

        Scene scene = new Scene(scrollPane, 1000, 700);

        stage.setTitle("New Loan Application");
        stage.setScene(scene);
        stage.show();
    }
    private int saveLoanApplication(
            String username,
            String selectedType,
            long amount,
            int tenure,
            String purpose,
            Map<String, TextField> categoryInputs)
            throws SQLException {

        String loanType;
        double interestRate;

        switch (selectedType) {

            case "Agricultural Loan":
                loanType = "AGRICULTURAL";
                interestRate = 7.5;
                break;

            case "Home Loan":
                loanType = "HOME";
                interestRate = 8.5;
                break;

            case "Student Loan":
                loanType = "STUDENT";
                interestRate = 9.0;
                break;

            case "Gold Loan":
                loanType = "GOLD";
                interestRate = 10.0;
                break;

            default:
                throw new SQLException("Invalid loan category.");
        }

        try (Connection connection = DatabaseManager.getConnection()) {

            connection.setAutoCommit(false);

            try {
                int applicationId = loanDAO.insertLoanApplication(
                    connection,
                    username,
                    loanType,
                    amount,
                    tenure,
                    interestRate,
                    purpose
                );

                switch (loanType) {

                    case "AGRICULTURAL":

                        loanDetailsDAO.insertAgriculturalLoanDetails(
                            connection,
                            applicationId,
                            getValue(categoryInputs, "Land Ownership").toUpperCase(),
                            Double.parseDouble(
                                getValue(categoryInputs, "Land Area (Acres)")
                            ),
                            getValue(categoryInputs, "Crop Type"),
                            getValue(categoryInputs, "Farming Purpose"),
                            getValue(categoryInputs, "Farming Season"),
                            Long.parseLong(
                                getValue(
                                    categoryInputs,
                                    "Estimated Annual Income"
                                )
                            )
                        );

                        break;

                    case "HOME":

                        loanDetailsDAO.insertHomeLoanDetails(
                            connection,
                            applicationId,
                            getValue(categoryInputs, "Property Address"),
                            Long.parseLong(
                                getValue(categoryInputs, "Property Value")
                            ),
                            Long.parseLong(
                                getValue(categoryInputs, "Down Payment")
                            ),
                            getValue(categoryInputs, "Employment Type"),
                            Long.parseLong(
                                getValue(categoryInputs, "Monthly Income")
                            )
                        );

                        break;

                    case "STUDENT":

                        loanDetailsDAO.insertStudentLoanDetails(
                            connection,
                            applicationId,
                            getValue(categoryInputs, "Institution Name"),
                            getValue(categoryInputs, "Course Name"),
                            Integer.parseInt(
                                getValue(
                                    categoryInputs,
                                    "Course Duration (Years)"
                                )
                            ),
                            getValue(categoryInputs, "Academic Year"),
                            Long.parseLong(
                                getValue(categoryInputs, "Tuition Fee")
                            ),
                            Long.parseLong(
                                getValue(
                                    categoryInputs,
                                    "Other Education Expenses"
                                )
                            )
                        );

                        break;

                    case "GOLD":

                        loanDetailsDAO.insertGoldLoanDetails(
                            connection,
                            applicationId,
                            getValue(categoryInputs, "Gold Description"),
                            Double.parseDouble(
                                getValue(
                                    categoryInputs,
                                    "Gross Weight (Grams)"
                                )
                            ),
                            getValue(categoryInputs, "Purity"),
                            Long.parseLong(
                                getValue(categoryInputs, "Assessed Value")
                            ),
                            amount
                        );

                        break;
                }

                connection.commit();

                return applicationId;

            } catch (SQLException | RuntimeException ex) {

                connection.rollback();

                throw ex;
            }
        }
    }

    private String getValue(
            Map<String, TextField> inputs,
            String fieldName) {

        return inputs.get(fieldName).getText().trim();
    }

    private boolean isNumericField(String fieldName) {

        return fieldName.equals("Land Area (Acres)") ||
               fieldName.equals("Estimated Annual Income") ||
               fieldName.equals("Property Value") ||
               fieldName.equals("Down Payment") ||
               fieldName.equals("Monthly Income") ||
               fieldName.equals("Course Duration (Years)") ||
               fieldName.equals("Tuition Fee") ||
               fieldName.equals("Other Education Expenses") ||
               fieldName.equals("Gross Weight (Grams)") ||
               fieldName.equals("Assessed Value");
    }

    private boolean isWholeNumberField(String fieldName) {

        return fieldName.equals("Estimated Annual Income") ||
               fieldName.equals("Property Value") ||
               fieldName.equals("Down Payment") ||
               fieldName.equals("Monthly Income") ||
               fieldName.equals("Course Duration (Years)") ||
               fieldName.equals("Tuition Fee") ||
               fieldName.equals("Other Education Expenses") ||
               fieldName.equals("Assessed Value");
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

        field.setMaxWidth(Double.MAX_VALUE);

        grid.add(container, column, row);

        GridPane.setHgrow(container, Priority.ALWAYS);
    }

    private void showMessage(
            String message,
            Stage owner) {

        Alert alert = new Alert(
            Alert.AlertType.INFORMATION
        );

        alert.setTitle("Loan Application");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.initOwner(owner);

        alert.showAndWait();
    }

    private void addCategoryField(
            GridPane container,
            Map<String, TextField> categoryInputs,
            String labelText) {

        Label label = new Label(labelText);

        label.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        TextField field = new TextField();

        field.setPromptText(
            "Enter " + labelText.toLowerCase()
        );

        field.setPrefHeight(40);
        field.setMaxWidth(Double.MAX_VALUE);
        field.setStyle(FIELD_STYLE);

        categoryInputs.put(labelText, field);

        VBox fieldBox = new VBox(7, label, field);

        int index = container.getChildren().size();

        int column = index % 2;
        int row = index / 2;

        container.add(fieldBox, column, row);

        GridPane.setHgrow(fieldBox, Priority.ALWAYS);
    }
}
