package service;

import model.Order;
import model.Product;
import model.CartItem;

import java.util.List;

public class DisplayService {

    public void showProducts(List<Product> products) {
        products.forEach(p ->
                System.out.printf("ID: %s NAME: %s PRICE: %s%n",
                        p.getId(),
                        p.getName(),
                        p.getBasePrice()
                )
        );
    }

    public void showCart(List<CartItem> items) {
        items.forEach(item ->
                System.out.printf("ID: %s NAME: %s QUANTITY: %d%n",
                        item.getProduct().getId(),
                        item.getProduct().getName(),
                        item.getQuantity()
                )
        );
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void ask(String message) {
        System.out.println(message);
    }

    public void showOrder(Order order) {
        System.out.printf("ORDER ID: %s TOTAL: %s DATE: %s%n",
                order.getOrderId(),
                order.getTotalPrice(),
                order.getOrderTime()
        );
    }
}