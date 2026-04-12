package service;

import model.Order;
import model.CartItem;
import model.Cart;


import java.math.BigDecimal;
import java.util.List;


public class OrderProcessor {
    private final TimeService timeService;

    public OrderProcessor(TimeService timeService) {
        this.timeService = timeService;
    }

    public Order createOrder(Cart cart) {
        List<CartItem> items = cart.getItems();
        BigDecimal totalPrice = items.stream()
                .map(item -> {
                    BigDecimal base = item.getProduct().getBasePrice();
                    BigDecimal configSum = item.getChosenConfigurations().stream()
                            .map(config -> config.getPrice())
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    BigDecimal itemPrice = base.add(configSum);
                    return itemPrice.multiply(BigDecimal.valueOf(item.getQuantity()));
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new Order("Order1", items, totalPrice, timeService.getCurrentTime());
    }

}
