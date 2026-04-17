package model;

import exception.EmptyCartException;
import service.OrderProcessor;

import java.util.ArrayList;
import java.util.List;
// reprezentuje koszyk usera
// przechowuje produkty wybrane przed złożeniem zamówienia
public class Cart {
    private final List<CartItem> items = new ArrayList<>();

    public void addItem(CartItem item) {
        items.add(item);
    }

    public List<CartItem> getItems() {
        return items;
    }

    public Order placeOrder(OrderProcessor processor) {
        if (items.isEmpty()) {
            throw new EmptyCartException("cart is empty");
        }
        return processor.createOrder(this);
    }
}