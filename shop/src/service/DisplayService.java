package service;

import model.Configuration;
import model.Order;
import model.Product;
import model.CartItem;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
// odpowiada za wyświetlanie danych w terminalu
public class DisplayService {
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")
                    .withZone(ZoneId.systemDefault());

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
        for (CartItem item : items) {
            System.out.printf("ID: %s NAME: %s QUANTITY: %d%n",
                    item.product().getId(),
                    item.product().getName(),
                    item.quantity()
            );
            for (Configuration config : item.chosenConfigurations()) {
                System.out.println("  - " + config.type() + ": " + config.name());
            }
        }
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
                FORMATTER.format(order.getOrderTime())
        );
    }

    public void showConfigurations(List<Configuration> configs) {
        for (int i = 0; i < configs.size(); i++) {
            Configuration c = configs.get(i);
            System.out.println((i + 1) + ". " + c.name() + " + " + c.price());
        }
    }
}