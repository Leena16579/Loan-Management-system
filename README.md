Loan Management System

A JavaFX desktop application for applying for and reviewing agricultural, home, student and gold loans, backed by a SQLite database.

Features

Customer

Register and log in
Apply for a loan with details specific to the loan type
Track application status and view application details
View profile, loan balances, repayment schedule and repayment history

Admin

View and review loan applications
Approve with a disbursement date, or reject with a decision note
View repayment information

Under the hood

Passwords hashed with salted PBKDF2 (HMAC-SHA256)
EMI calculation and moratorium periods based on loan type and amount
DAO classes for database access using JDBC and prepared statements
Abstract Loan class extended by four loan types
Tech Stack

Java 26, JavaFX 27, SQLite (JDBC), Maven

Project Structure
src/main/java/com/loanmanagement/
├── Main.java      # Login screen and entry point
├── controller/    # JavaFX screens
├── service/       # EMI, moratorium, approval and repayment logic
├── dao/           # Database queries
├── model/         # Domain and table classes
└── util/          # Database connection and password hashing
Getting Started

You need JDK 26, Maven and the sqlite3 command-line tool. Run all commands from the project root.

Create the database:
bash
mvn compile exec:java -Dexec.mainClass=com.loanmanagement.util.DatabaseManager
Add the repayment columns:
bash
sqlite3 loan_management.db "ALTER TABLE repayments ADD COLUMN installment_number INTEGER;"
sqlite3 loan_management.db "ALTER TABLE repayments ADD COLUMN due_date TEXT;"
sqlite3 loan_management.db "CREATE UNIQUE INDEX unique_loan_installment ON repayments(application_id, installment_number);"
Start the app:
bash
mvn javafx:run
To create an admin, register an account in the app, then run:
bash
sqlite3 loan_management.db "UPDATE users SET role='ADMIN' WHERE username='your_username';"
Future Improvements
Record repayments from the user interface (the service logic exists but is not yet connected to a screen)
Close fully repaid loans automatically
Add automated unit tests
Author

Samineni Leena Chowdary
