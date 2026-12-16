package com.loanmanagement.model;

public class Customer extends User {

    private int customerId;
    private String fullName;
    private String email;
    private String phone;
    private String dateOfBirth;
    private String address;
    private String customerCreatedAt;

    public Customer(
            int userId,
            String userName,
            String passwordHash,
            String role,
            String userCreatedAt,
            int customerId,
            String fullName,
            String email,
            String phone,
            String dateOfBirth,
            String address,
            String customerCreatedAt) {

        super(userId, userName, passwordHash, role, userCreatedAt);

        this.customerId = customerId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.customerCreatedAt = customerCreatedAt;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public String getAddress() {
        return address;
    }

    public String getCustomerCreatedAt() {
        return customerCreatedAt;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
