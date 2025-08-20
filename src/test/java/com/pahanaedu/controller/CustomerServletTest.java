package com.pahanaedu.controller;
import com.pahanaedu.model.Customer;
import com.pahanaedu.service.CustomerService;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

public class CustomerServletTest {
    @Mock
    private HttpServletRequest request;
    @Mock
    private HttpServletResponse response;
    @Mock
    private HttpSession session;
    @Mock
    private RequestDispatcher requestDispatcher;
    @Mock
    private CustomerService customerService;

    @InjectMocks
    private CustomerServlet customerServlet;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        when(request.getSession(false)).thenReturn(session);
        when(request.getRequestDispatcher(anyString())).thenReturn(requestDispatcher);
    }

    @Test
    public void testDoGetUnauthenticated() throws ServletException, IOException {
        when(session.getAttribute("user")).thenReturn(null);
        when(request.getContextPath()).thenReturn("/PahanaEdu_war");

        customerServlet.doGet(request, response);

        verify(response).sendRedirect("/PahanaEdu_war/login");
        verify(customerService, never()).getAllCustomers();
    }

    @Test
    public void testDoGetListCustomers() throws ServletException, IOException {
        when(session.getAttribute("user")).thenReturn("admin");
        when(request.getParameter("action")).thenReturn(null);
        List<Customer> customers = Arrays.asList(
                new Customer("C001", "John Doe", "123 Main St", "555-1234", 100.5),
                new Customer("C002", "Jane Doe", "456 Oak St", "555-5678", 200.0)
        );
        when(customerService.getAllCustomers()).thenReturn(customers);

        customerServlet.doGet(request, response);

        verify(request).setAttribute("customerList", customers);
        verify(request).getRequestDispatcher("/jsp/customer.jsp");
        verify(requestDispatcher).forward(request, response);
    }

    @Test
    public void testDoGetEditCustomer() throws ServletException, IOException {
        when(session.getAttribute("user")).thenReturn("admin");
        when(request.getParameter("action")).thenReturn("edit");
        when(request.getParameter("accountNumber")).thenReturn("C001");
        Customer customer = new Customer("C001", "John Doe", "123 Main St", "555-1234", 100.5);
        List<Customer> customers = Arrays.asList(customer);
        when(customerService.getCustomerByAccountNumber("C001")).thenReturn(customer);
        when(customerService.getAllCustomers()).thenReturn(customers);

        customerServlet.doGet(request, response);

        verify(request).setAttribute("customerToEdit", customer);
        verify(request).setAttribute("customerList", customers);
        verify(request).getRequestDispatcher("/jsp/customer.jsp");
        verify(requestDispatcher).forward(request, response);
    }

    @Test
    public void testDoGetDeleteCustomer() throws ServletException, IOException {
        when(session.getAttribute("user")).thenReturn("admin");
        when(request.getParameter("action")).thenReturn("delete");
        when(request.getParameter("accountNumber")).thenReturn("C001");
        when(request.getContextPath()).thenReturn("/PahanaEdu_war");

        customerServlet.doGet(request, response);

        verify(customerService).deleteCustomer("C001");
        verify(session).setAttribute("message", "Customer deleted successfully.");
        verify(response).sendRedirect("/PahanaEdu_war/customer");
    }

    @Test
    public void testDoGetBillCustomer() throws ServletException, IOException {
        when(session.getAttribute("user")).thenReturn("admin");
        when(request.getParameter("action")).thenReturn("bill");
        when(request.getParameter("accountNumber")).thenReturn("C001");
        Customer customer = new Customer("C001", "John Doe", "123 Main St", "555-1234", 100.5);
        when(customerService.getCustomerByAccountNumber("C001")).thenReturn(customer);
        when(customerService.calculateBill("C001")).thenReturn(1005.0);

        customerServlet.doGet(request, response);

        verify(request).setAttribute("customer", customer);
        verify(request).setAttribute("billAmount", 1005.0);
        verify(request).getRequestDispatcher("/jsp/bill.jsp");
        verify(requestDispatcher).forward(request, response);
    }

    @Test
    public void testDoPostAddCustomer() throws ServletException, IOException {
        when(session.getAttribute("user")).thenReturn("admin");
        when(request.getParameter("action")).thenReturn("add");
        when(request.getParameter("accountNumber")).thenReturn("C001");
        when(request.getParameter("name")).thenReturn("John Doe");
        when(request.getParameter("address")).thenReturn("123 Main St");
        when(request.getParameter("telephone")).thenReturn("555-1234");
        when(request.getParameter("unitsConsumed")).thenReturn("100.5");
        when(request.getContextPath()).thenReturn("/PahanaEdu_war");

        customerServlet.doPost(request, response);

        verify(customerService).addCustomer(argThat(customer ->
                customer.getAccountNumber().equals("C001") &&
                        customer.getName().equals("John Doe") &&
                        customer.getAddress().equals("123 Main St") &&
                        customer.getTelephone().equals("555-1234") &&
                        customer.getUnitsConsumed() == 100.5));
        verify(session).setAttribute("message", "Customer added successfully.");
        verify(response).sendRedirect("/PahanaEdu_war/customer");
    }

}
