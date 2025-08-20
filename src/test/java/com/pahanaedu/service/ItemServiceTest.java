package com.pahanaedu.service;

import com.pahanaedu.dao.ItemDAO;
import com.pahanaedu.model.Item;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ItemServiceTest {
    @Mock
    private ItemDAO itemDAO;

    @InjectMocks
    private ItemService itemService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testAddItem() {
        Item item = new Item("1234567890", "Test Book", "Author", 29.99, 10);
        itemService.addItem(item);
        verify(itemDAO, times(1)).addItem(item);
    }

    @Test
    public void testAddItemInvalidIsbn() {
        Item item = new Item("", "Test Book", "Author", 29.99, 10);
        itemService.addItem(item);
        verify(itemDAO, never()).addItem(item);
    }

    @Test
    public void testGetAllItems() {
        List<Item> items = Arrays.asList(
                new Item("1234567890", "Book1", "Author1", 29.99, 10),
                new Item("0987654321", "Book2", "Author2", 39.99, 20)
        );
        when(itemDAO.getAllItems()).thenReturn(items);
        List<Item> result = itemService.getAllItems();
        assertEquals(2, result.size());
        verify(itemDAO, times(1)).getAllItems();
    }

}
