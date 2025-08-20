package com.pahanaedu.dao;

import com.pahanaedu.model.Customer;
import com.pahanaedu.util.DBConnection;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerDAOTest {
    private CustomerDAO customerDAO;

    @BeforeEach
    public void setUp() {
        System.setProperty("env", "test");
        customerDAO = new CustomerDAO();
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute("DROP TABLE IF EXISTS customers");
            stmt.execute("CREATE TABLE customers (accountNumber VARCHAR(20) PRIMARY KEY, name VARCHAR(100), address VARCHAR(200), telephone VARCHAR(20), unitsConsumed DOUBLE)");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testAddAndGetCustomer() {
        Customer customer = new Customer("C001", "John Doe", "123 Main St", "555-1234", 100.5);
        customerDAO.addCustomer(customer);
        Customer retrieved = customerDAO.getCustomerByAccountNumber("C001");
        assertNotNull(retrieved);
        assertEquals("John Doe", retrieved.getName());
        assertEquals(100.5, retrieved.getUnitsConsumed(), 0.01);
    }

    @Test
    public void testGetAllCustomers() {
        customerDAO.addCustomer(new Customer("C001", "John Doe", "123 Main St", "555-1234", 100.5));
        customerDAO.addCustomer(new Customer("C002", "Jane Doe", "456 Oak St", "555-5678", 200.0));
        List<Customer> customers = customerDAO.getAllCustomers();
        assertEquals(2, customers.size());
    }

    @Test
    public void testUpdateCustomer() {
        Customer customer = new Customer("C001", "John Doe", "123 Main St", "555-1234", 100.5);
        customerDAO.addCustomer(customer);
        customer.setName("John Smith");
        customerDAO.updateCustomer(customer);
        Customer retrieved = customerDAO.getCustomerByAccountNumber("C001");
        assertEquals("John Smith", retrieved.getName());
    }

    @Test
    public void testDeleteCustomer() {
        Customer customer = new Customer("C001", "John Doe", "123 Main St", "555-1234", 100.5);
        customerDAO.addCustomer(customer);
        customerDAO.deleteCustomer("C001");
        Customer retrieved = customerDAO.getCustomerByAccountNumber("C001");
        assertNull(retrieved);
    }



}
