package com.pahanaedu.service;

import com.pahanaedu.dao.ItemDAO;
import com.pahanaedu.model.Item;

import java.sql.SQLException;
import java.util.List;

public class ItemService {
    private ItemDAO itemDAO = new ItemDAO();

    public void addItem(Item item) {
        itemDAO.addItem(item);
    }

    public void updateItem(Item item) {
        itemDAO.updateItem(item);
    }

    public void deleteItem(String isbn) {
        itemDAO.deleteItem(isbn);
    }

    public List<Item> getAllItems() {
        return itemDAO.getAllItems();
    }

    public Item getItemByIsbn(String isbn) {
        return itemDAO.getItemByIsbn(isbn);
    }
}

