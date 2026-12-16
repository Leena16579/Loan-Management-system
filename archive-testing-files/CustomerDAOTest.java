package com.loanmanagement;

import com.loanmanagement.dao.CustomerDAO;

public class CustomerDAOTest {

    public static void main(String[] args) {

        CustomerDAO customerDAO = new CustomerDAO();

        System.out.println("Retrieving Customer Details...\n");

        customerDAO.getCustomerById(1);
    }
}
