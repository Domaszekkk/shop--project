package config;

import model.Cart;
import repository.OrderRepository;
import repository.ProductRepository;
import service.*;
import ui.ShopTerminal;

import java.util.Scanner;

public class AppConfig {

    public static ShopTerminal createTerminal() {
        ProductRepository productRepository = new ProductRepository();
        ProductManager productManager = new ProductManager(productRepository);
        TimeService timeService = new TimeService();
        OrderProcessor orderProcessor = new OrderProcessor(timeService);
        DisplayService displayService = new DisplayService();
        Scanner scanner = new Scanner(System.in);
        OrderRepository orderRepository = new OrderRepository();
        Cart cart = new Cart();

        return new ShopTerminal(
                productManager,
                cart,
                orderProcessor,
                displayService,
                scanner,
                orderRepository
        );
    }
}