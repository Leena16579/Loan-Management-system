package com.loanmanagement.controller;

import com.loanmanagement.dao.DashboardDAO;

import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Pos;
import javafx.geometry.Insets;

public class CustomerDashboardView {

    public void show(Stage stage, String username, String role) {

        DashboardDAO dashboardDAO = new DashboardDAO();
        int[] stats = dashboardDAO.getCustomerDashboardStats(username);

        Label brand = new Label("LMS");
        brand.setStyle(
            "-fx-font-size: 25px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label pageName = new Label("Dashboard");
        pageName.setStyle(
            "-fx-font-size: 15px;" +
            "-fx-text-fill: #788579;"
        );

        Button logoutButton = new Button("Logout");
        logoutButton.setStyle(
            "-fx-background-color: #344E41;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8px;" +
            "-fx-padding: 9 22;" +
            "-fx-cursor: hand;"
        );

        logoutButton.setOnAction(e -> {
            new com.loanmanagement.Main().start(stage);
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox navigation = new HBox(
            20, brand, pageName, spacer, logoutButton
        );

        navigation.setAlignment(Pos.CENTER_LEFT);
        navigation.setPadding(new Insets(20, 45, 20, 45));
        navigation.setStyle("-fx-background-color: white;");

        Label welcome = new Label("Welcome, " + username + "!");
        welcome.setStyle(
            "-fx-font-size: 30px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label subtitle = new Label(
            "Manage your loans and track your financial journey."
        );

        subtitle.setStyle(
            "-fx-font-size: 15px;" +
            "-fx-text-fill: #788579;"
        );

        VBox welcomeSection = new VBox(10, welcome, subtitle);
        welcomeSection.setPadding(new Insets(35, 0, 20, 0));

        VBox card1 = createCard(
            "Total Applications",
            String.valueOf(stats[0]),
            "Your loan applications"
        );

        VBox card2 = createCard(
            "Approved Loans",
            String.valueOf(stats[1]),
            "Successfully approved"
        );

        VBox card3 = createCard(
            "Pending Loans",
            String.valueOf(stats[2]),
            "Awaiting approval"
        );

        HBox summaryCards = new HBox(20, card1, card2, card3);

        HBox.setHgrow(card1, Priority.ALWAYS);
        HBox.setHgrow(card2, Priority.ALWAYS);
        HBox.setHgrow(card3, Priority.ALWAYS);

        Label featuresHeading = new Label("Quick Actions");
        featuresHeading.setStyle(
            "-fx-font-size: 22px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        VBox applyCard = createFeatureCard(
            "Apply for a Loan",
            "Explore loan options and submit a new application.",
            "Apply Now",
            stage,
            username
        );

        VBox applicationsCard = createFeatureCard(
            "My Applications",
            "View your submitted applications and their status.",
            "View Applications",
            stage,
            username
        );

        VBox repaymentCard = createFeatureCard(
            "Repayments",
            "Check EMI details and repayment history.",
            "View Repayments",
            stage,
            username
        );

        VBox profileCard = createFeatureCard(
            "My Profile",
            "View your personal and account information.",
            "View Profile",
            stage,
            username
        );

        GridPane featureGrid = new GridPane();
        featureGrid.setHgap(20);
        featureGrid.setVgap(20);

        featureGrid.add(applyCard, 0, 0);
        featureGrid.add(applicationsCard, 1, 0);
        featureGrid.add(repaymentCard, 0, 1);
        featureGrid.add(profileCard, 1, 1);

        ColumnConstraints col1 = new ColumnConstraints();
        ColumnConstraints col2 = new ColumnConstraints();

        col1.setPercentWidth(50);
        col2.setPercentWidth(50);

        featureGrid.getColumnConstraints().addAll(col1, col2);

        VBox content = new VBox(
            22,
            welcomeSection,
            summaryCards,
            featuresHeading,
            featureGrid
        );

        content.setPadding(new Insets(20, 55, 40, 55));

        VBox root = new VBox(navigation, content);
        root.setStyle("-fx-background-color: #F5F1E8;");

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);

        scrollPane.setStyle(
            "-fx-background: #F5F1E8;" +
            "-fx-background-color: #F5F1E8;"
        );

        Scene scene = new Scene(scrollPane, 1050, 750);

        stage.setTitle("Customer Dashboard");
        stage.setScene(scene);
        stage.setMinWidth(850);
        stage.setMinHeight(650);
        stage.show();
    }

    private VBox createCard(
            String title,
            String value,
            String description) {

        Label titleLabel = new Label(title);
        titleLabel.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #788579;"
        );

        Label valueLabel = new Label(value);
        valueLabel.setStyle(
            "-fx-font-size: 27px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label descriptionLabel = new Label(description);
        descriptionLabel.setStyle(
            "-fx-font-size: 12px;" +
            "-fx-text-fill: #929C8E;"
        );

        VBox card = new VBox(
            12, titleLabel, valueLabel, descriptionLabel
        );

        card.setPadding(new Insets(22));
        card.setMinHeight(140);

        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 13px;" +
            "-fx-border-color: #DCE4D8;" +
            "-fx-border-radius: 13px;"
        );

        return card;
    }

    private VBox createFeatureCard(
            String title,
            String description,
            String buttonText,
            Stage stage,
            String username) {

        Label titleLabel = new Label(title);
        titleLabel.setStyle(
            "-fx-font-size: 18px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label descriptionLabel = new Label(description);
        descriptionLabel.setWrapText(true);

        descriptionLabel.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-text-fill: #788579;"
        );

        Button actionButton = new Button(buttonText);

        actionButton.setStyle(
            "-fx-background-color: #344E41;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 7px;" +
            "-fx-padding: 8 18;" +
            "-fx-cursor: hand;"
        );

        actionButton.setOnAction(e -> {

            if (buttonText.equals("Apply Now")) {

    new LoanApplicationView().show(stage, username);

} else if (buttonText.equals("View Applications")) {

    new MyApplicationsView().show(stage, username);

} else if (buttonText.equals("View Repayments")) {

    new CustomerRepaymentView().show(stage, username);

} else if (buttonText.equals("View Profile")) {

    new CustomerProfileView().show(stage, username);

} 
 else {

    Alert alert = new Alert(Alert.AlertType.INFORMATION);

    alert.setTitle(title);
    alert.setHeaderText(title);

    alert.setContentText(
        "This feature will be connected in the next step."
    );

    alert.showAndWait();
}
        });

        VBox card = new VBox(
            15, titleLabel, descriptionLabel, actionButton
        );

        card.setPadding(new Insets(22));
        card.setMinHeight(175);

        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 13px;" +
            "-fx-border-color: #DCE4D8;" +
            "-fx-border-radius: 13px;"
        );

        return card;
    }
}
