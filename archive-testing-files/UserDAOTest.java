package com.loanmanagement;

import com.loanmanagement.dao.UserDAO;

public class UserDAOTest {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAO();

        System.out.println("Retrieving User Details...\n");

        userDAO.getUserByUsername("customer01");
    }
}
