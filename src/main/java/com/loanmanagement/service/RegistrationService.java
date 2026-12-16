package com.loanmanagement.service;

import java.sql.Connection;
import java.sql.SQLException;

import com.loanmanagement.dao.UserDAO;
import com.loanmanagement.dao.CustomerDAO;
import com.loanmanagement.util.DatabaseManager;

public class RegistrationService {

    private UserDAO userDAO = new UserDAO();
    private CustomerDAO customerDAO = new CustomerDAO();

    public void registerCustomer(
            String username,
            String passwordHash,
            String fullName,
            String email,
            String phone,
            String dateOfBirth,
            String address) throws SQLException {

        try (Connection connection =
                 DatabaseManager.getConnection()) {

            connection.setAutoCommit(false);

            try {

                int userId = userDAO.insertUser(
                    connection,
                    username,
                    passwordHash,
                    "CUSTOMER"
                );

                customerDAO.insertCustomer(
                    connection,
                    userId,
                    fullName,
                    email,
                    phone,
                    dateOfBirth,
                    address
                );

                connection.commit();

                System.out.println(
                    "Customer registered successfully!"
                );

            } catch (SQLException e) {

                connection.rollback();
                throw e;
            }
        }
    }
}
