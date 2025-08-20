package com.pahanaedu.controller;

import com.pahanaedu.model.Item;
import com.pahanaedu.service.ItemService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import java.util.List;


@WebServlet("/item")
public class ItemServlet extends HttpServlet {
    private ItemService itemService = new ItemService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");
        if (action == null || action.isEmpty()) {
            List<Item> itemList = itemService.getAllItems();
            request.setAttribute("itemList", itemList);
            request.getRequestDispatcher("/jsp/item.jsp").forward(request, response);
        } else if ("edit".equals(action)) {
            String isbn = request.getParameter("isbn");
            Item item = itemService.getItemByIsbn(isbn);
            request.setAttribute("itemToEdit", item);
            List<Item> itemList = itemService.getAllItems();
            request.setAttribute("itemList", itemList);
            request.getRequestDispatcher("/jsp/item.jsp").forward(request, response);
        } else if ("delete".equals(action)) {
            String isbn = request.getParameter("isbn");
            itemService.deleteItem(isbn);
            session.setAttribute("message", "Item deleted successfully.");
            response.sendRedirect(request.getContextPath() + "/item");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, NumberFormatException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");
        String isbn = request.getParameter("isbn");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        double price = Double.parseDouble(request.getParameter("price"));
        int stock = Integer.parseInt(request.getParameter("stock"));

        Item item = new Item(isbn, title, author, price, stock);

        if ("add".equals(action)) {
            itemService.addItem(item);
            session.setAttribute("message", "Item added successfully.");
        } else if ("update".equals(action)) {
            itemService.updateItem(item);
            session.setAttribute("message", "Item updated successfully.");
        }

        response.sendRedirect(request.getContextPath() + "/item");
    }
}
