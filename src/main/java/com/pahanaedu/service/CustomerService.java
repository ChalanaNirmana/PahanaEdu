package com.pahanaedu.service;

import com.pahanaedu.dao.CustomerDAO;
import com.pahanaedu.model.Customer;

import java.util.List;

public class CustomerService {
    private CustomerDAO customerDAO = new CustomerDAO();

    public void addCustomer(Customer customer) {
        customerDAO.addCustomer(customer);
    }

    public void updateCustomer(Customer customer) {
        customerDAO.updateCustomer(customer);
    }

    public void deleteCustomer(String accountNumber) {
        customerDAO.deleteCustomer(accountNumber);
    }

    public List<Customer> getAllCustomers() {
        return customerDAO.getAllCustomers();
    }

    public Customer getCustomerByAccountNumber(String accountNumber) {
        return customerDAO.getCustomerByAccountNumber(accountNumber);
    }

    public double calculateBill(String accountNumber) {
        Customer customer = getCustomerByAccountNumber(accountNumber);
        if (customer != null) {
            // Assuming a fixed rate of $10 per unit; adjust as needed
            double ratePerUnit = 10.0;
            return customer.getUnitsConsumed() * ratePerUnit;
        }
        return 0.0;
    }
}