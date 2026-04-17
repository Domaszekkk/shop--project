package service;

import model.Configuration;
import model.Order;
import model.CartItem;
import model.Cart;


import java.math.BigDecimal;
import java.util.List;

// odpowiada za tworzenie zamówienia i liczenie ceny
public class OrderProcessor {
    private final TimeService timeService;

    public OrderProcessor(TimeService timeService) {
        this.timeService = timeService;
    }

    // liczenie całkowitej ceny zamówienia:
    // 1.dla każdego itemu bierzemy cenę bazową produktu
    // 2.odajemy ceny konfiguracji
    // 3.mnożymy przez ilość
    // 4.sumujemy wszystko w jedną wartość
    public Order createOrder(Cart cart) {
        List<CartItem> items = cart.getItems();
        BigDecimal totalPrice = items.stream()
                .map(item -> {
                    BigDecimal base = item.product().getBasePrice();
                    BigDecimal configSum = item.chosenConfigurations().stream()
                            .map(Configuration::price)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    BigDecimal itemPrice = base.add(configSum);
                    return itemPrice.multiply(BigDecimal.valueOf(item.quantity()));
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new Order("Order", items, totalPrice, timeService.getCurrentTime());
    }
}