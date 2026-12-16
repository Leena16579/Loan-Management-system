package com.loanmanagement.controller;

import javafx.geometry.Insets;
import javafx.geometry.Pos;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AdminDashboardView {

    public void show(Stage stage, String username) {

        Label brand = new Label("LMS");

        brand.setStyle(
            "-fx-font-size: 22px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #C6A969;"
        );

        Label heading = new Label("Admin Dashboard");

        heading.setStyle(
            "-fx-font-size: 28px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label welcome = new Label("Welcome, " + username);

        welcome.setStyle(
            "-fx-font-size: 15px;" +
            "-fx-text-fill: #788579;"
        );

        Label subtitle = new Label(
            "Manage customer loan applications and repayments."
        );

        subtitle.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #788579;"
        );

        VBox applicationCard = createCard(
            "All Applications",
            "View and manage all customer loan applications.",
            "View Applications",
            () -> new AdminApplicationsView().show(stage, username)
        );

        VBox pendingCard = createCard(
    "Pending Applications",
    "Review loan applications waiting for approval.",
    "Review Applications",
    () -> new AdminApplicationsView().showPending(stage, username)
);

        VBox repaymentCard = createCard(
    "Repayment Management",
    "Monitor customer loan repayments.",
    "Manage Repayments",
    () -> new AdminRepaymentView().show(stage, username)
);

        GridPane cards = new GridPane();

        cards.setHgap(20);
        cards.setVgap(20);

        cards.add(applicationCard, 0, 0);
        cards.add(pendingCard, 1, 0);
        cards.add(repaymentCard, 0, 1);

        Button logoutButton = new Button("Logout");

        logoutButton.setStyle(
            "-fx-background-color: #344E41;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8px;" +
            "-fx-padding: 10px 25px;" +
            "-fx-cursor: hand;"
        );

        logoutButton.setOnAction(e -> {
            new com.loanmanagement.Main().start(stage);
        });

        VBox mainCard = new VBox(
            20,
            brand,
            heading,
            welcome,
            subtitle,
            cards,
            logoutButton
        );

        mainCard.setAlignment(Pos.CENTER_LEFT);
        mainCard.setPadding(new Insets(35));
        mainCard.setMaxWidth(1000);

        mainCard.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 18px;"
        );

        VBox root = new VBox(mainCard);

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));

        root.setStyle(
            "-fx-background-color: #F5F1E8;"
        );

        Scene scene = new Scene(root, 1100, 700);

        stage.setTitle("Admin Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    private VBox createCard(
            String title,
            String description,
            String buttonText,
            Runnable action) {

        Label heading = new Label(title);

        heading.setStyle(
            "-fx-font-size: 19px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #344E41;"
        );

        Label details = new Label(description);

        details.setWrapText(true);

        details.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-text-fill: #788579;"
        );

        Button button = new Button(buttonText);

        button.setStyle(
            "-fx-background-color: #588157;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8px;" +
            "-fx-padding: 9px 18px;" +
            "-fx-cursor: hand;"
        );

        button.setOnAction(e -> action.run());

        VBox card = new VBox(
            15,
            heading,
            details,
            button
        );

        card.setPadding(new Insets(22));
        card.setPrefWidth(420);
        card.setPrefHeight(180);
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
