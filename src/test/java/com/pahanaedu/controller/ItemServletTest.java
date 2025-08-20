package com.pahanaedu.controller;
import com.pahanaedu.model.Item;
import com.pahanaedu.service.ItemService;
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

public class ItemServletTest {
    @Mock
    private HttpServletRequest request;
    @Mock
    private HttpServletResponse response;
    @Mock
    private HttpSession session;
    @Mock
    private RequestDispatcher requestDispatcher;
    @Mock
    private ItemService itemService;

    @InjectMocks
    private ItemServlet itemServlet;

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

        itemServlet.doGet(request, response);

        verify(response).sendRedirect("/PahanaEdu_war/login");
        verify(itemService, never()).getAllItems();
    }

    @Test
    public void testDoGetListItems() throws ServletException, IOException {
        when(session.getAttribute("user")).thenReturn("admin");
        when(request.getParameter("action")).thenReturn(null);
        List<Item> items = Arrays.asList(
                new Item("1234567890", "Book1", "Author1", 29.99, 10),
                new Item("0987654321", "Book2", "Author2", 39.99, 20)
        );
        when(itemService.getAllItems()).thenReturn(items);

        itemServlet.doGet(request, response);

        verify(request).setAttribute("itemList", items);
        verify(request).getRequestDispatcher("/jsp/item.jsp");
        verify(requestDispatcher).forward(request, response);
    }

    @Test
    public void testDoGetEditItem() throws ServletException, IOException {
        when(session.getAttribute("user")).thenReturn("admin");
        when(request.getParameter("action")).thenReturn("edit");
        when(request.getParameter("isbn")).thenReturn("1234567890");
        Item item = new Item("1234567890", "Test Book", "Author", 29.99, 10);
        List<Item> items = Arrays.asList(item);
        when(itemService.getItemByIsbn("1234567890")).thenReturn(item);
        when(itemService.getAllItems()).thenReturn(items);

        itemServlet.doGet(request, response);

        verify(request).setAttribute("itemToEdit", item);
        verify(request).setAttribute("itemList", items);
        verify(request).getRequestDispatcher("/jsp/item.jsp");
        verify(requestDispatcher).forward(request, response);
    }

    @Test
    public void testDoGetDeleteItem() throws ServletException, IOException {
        when(session.getAttribute("user")).thenReturn("admin");
        when(request.getParameter("action")).thenReturn("delete");
        when(request.getParameter("isbn")).thenReturn("1234567890");
        when(request.getContextPath()).thenReturn("/PahanaEdu_war");

        itemServlet.doGet(request, response);

        verify(itemService).deleteItem("1234567890");
        verify(session).setAttribute("message", "Item deleted successfully.");
        verify(response).sendRedirect("/PahanaEdu_war/item");
    }

    @Test
    public void testDoPostAddItem() throws ServletException, IOException {
        when(session.getAttribute("user")).thenReturn("admin");
        when(request.getParameter("action")).thenReturn("add");
        when(request.getParameter("isbn")).thenReturn("1234567890");
        when(request.getParameter("title")).thenReturn("Test Book");
        when(request.getParameter("author")).thenReturn("Author");
        when(request.getParameter("price")).thenReturn("29.99");
        when(request.getParameter("stock")).thenReturn("10");
        when(request.getContextPath()).thenReturn("/PahanaEdu_war");

        itemServlet.doPost(request, response);

        verify(itemService).addItem(argThat(item ->
                item.getIsbn().equals("1234567890") &&
                        item.getTitle().equals("Test Book") &&
                        item.getAuthor().equals("Author") &&
                        item.getPrice() == 29.99 &&
                        item.getStock() == 10));
        verify(session).setAttribute("message", "Item added successfully.");
        verify(response).sendRedirect("/PahanaEdu_war/item");
    }

}
