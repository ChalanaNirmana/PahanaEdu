package com.pahanaedu.controller;

import com.pahanaedu.model.Customer;
import com.pahanaedu.service.CustomerService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/customer")
public class CustomerServlet extends HttpServlet {
    private CustomerService customerService = new CustomerService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            // ✅ redirect to LoginServlet mapping
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");

        if (action == null || action.isEmpty()) {
            // ✅ default: show all customers
            List<Customer> customerList = customerService.getAllCustomers();
            request.setAttribute("customerList", customerList);
            request.getRequestDispatcher("/jsp/customer.jsp").forward(request, response);

        } else if ("edit".equals(action)) {
            String accountNumber = request.getParameter("accountNumber");
            Customer customer = customerService.getCustomerByAccountNumber(accountNumber);
            request.setAttribute("customerToEdit", customer);

            List<Customer> customerList = customerService.getAllCustomers();
            request.setAttribute("customerList", customerList);

            request.getRequestDispatcher("/jsp/customer.jsp").forward(request, response);

        } else if ("delete".equals(action)) {
            String accountNumber = request.getParameter("accountNumber");
            customerService.deleteCustomer(accountNumber);

            // ✅ use session to pass flash message
            session.setAttribute("message", "Customer deleted successfully.");
            response.sendRedirect(request.getContextPath() + "/customer");

        } else if ("bill".equals(action)) {
            String accountNumber = request.getParameter("accountNumber");
            Customer customer = customerService.getCustomerByAccountNumber(accountNumber);
            double billAmount = customerService.calculateBill(accountNumber);

            request.setAttribute("customer", customer);
            request.setAttribute("billAmount", billAmount);
            request.getRequestDispatcher("/jsp/bill.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");
        String accountNumber = request.getParameter("accountNumber");
        String name = request.getParameter("name");
        String address = request.getParameter("address");
        String telephone = request.getParameter("telephone");
        double unitsConsumed = Double.parseDouble(request.getParameter("unitsConsumed"));

        Customer customer = new Customer(accountNumber, name, address, telephone, unitsConsumed);

        if ("add".equals(action)) {
            customerService.addCustomer(customer);
            session.setAttribute("message", "Customer added successfully.");
        } else if ("update".equals(action)) {
            customerService.updateCustomer(customer);
            session.setAttribute("message", "Customer updated successfully.");
        }

        // ✅ redirect to servlet to reload table
        response.sendRedirect(request.getContextPath() + "/customer");
    }
}
