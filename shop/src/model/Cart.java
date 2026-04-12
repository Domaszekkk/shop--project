package model;

import service.OrderProcessor;
import model.CartItem;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<CartItem> items = new ArrayList<>();

    public void addItem(CartItem item) {
        items.add(item);
    }

    public List<CartItem> getItems() {
        return items;
    }

    public Order placeOrder(OrderProcessor processor) {
        return processor.createOrder(this);
    }
}