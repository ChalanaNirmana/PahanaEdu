package com.pahanaedu.dao;

import com.pahanaedu.model.Item;
import com.pahanaedu.util.DBConnection;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ItemDAOTest {
    private ItemDAO itemDAO;

    @BeforeEach
    public void setUp() {
        System.setProperty("env", "test");
        itemDAO = new ItemDAO();
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute("DROP TABLE IF EXISTS items");
            stmt.execute("CREATE TABLE items (isbn VARCHAR(20) PRIMARY KEY, title VARCHAR(100), author VARCHAR(100), price DOUBLE, stock INT)");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testAddAndGetItem() {
        Item item = new Item("1234567890", "Test Book", "Author", 29.99, 10);
        itemDAO.addItem(item);
        Item retrieved = itemDAO.getItemByIsbn("1234567890");
        assertNotNull(retrieved);
        assertEquals("Test Book", retrieved.getTitle());
        assertEquals(29.99, retrieved.getPrice(), 0.01);
    }

    @Test
    public void testGetAllItems() {
        itemDAO.addItem(new Item("1234567890", "Book1", "Author1", 29.99, 10));
        itemDAO.addItem(new Item("0987654321", "Book2", "Author2", 39.99, 20));
        List<Item> items = itemDAO.getAllItems();
        assertEquals(2, items.size());
    }

    @Test
    public void testUpdateItem() {
        Item item = new Item("1234567890", "Test Book", "Author", 29.99, 10);
        itemDAO.addItem(item);
        item.setTitle("Updated Book");
        itemDAO.updateItem(item);
        Item retrieved = itemDAO.getItemByIsbn("1234567890");
        assertEquals("Updated Book", retrieved.getTitle());
    }

    @Test
    public void testDeleteItem() {
        Item item = new Item("1234567890", "Test Book", "Author", 29.99, 10);
        itemDAO.addItem(item);
        itemDAO.deleteItem("1234567890");
        Item retrieved = itemDAO.getItemByIsbn("1234567890");
        assertNull(retrieved);
    }

}
