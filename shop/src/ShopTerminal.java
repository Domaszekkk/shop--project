import exception.EmptyCartException;
import exception.InvalidQuantityException;
import exception.ProductNotFoundException;
import model.*;
import repository.OrderRepository;
import service.DisplayService;
import service.OrderProcessor;
import service.ProductManager;
import service.TimeService;
import repository.ProductRepository;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class ShopTerminal {
    private final ProductManager productManager;
    private final Cart cart;
    private final OrderProcessor orderProcessor;
    private final Scanner scanner;
    private final DisplayService displayService;
    private final TimeService timeService;
    private final OrderRepository orderRepository;

    public ShopTerminal() {
        ProductRepository productRepository = new ProductRepository();
        this.productManager = new ProductManager(productRepository);
        this.cart = new Cart();
        this.scanner = new Scanner(System.in);
        this.displayService = new DisplayService();
        this.timeService = new TimeService();
        this.orderProcessor = new OrderProcessor(timeService);
        this.orderRepository= new OrderRepository();
    }

    public void start() {
        boolean running = true;

        while (running) {
            showMenu();
            int option = scanner.nextInt();
            scanner.nextLine();
            switch (option) {
                case 1 -> showProducts();
                case 2 -> addToCart();
                case 3 -> showCart();
                case 4 -> placeOrder();
                case 5 -> running = false;
                default -> System.out.println("inappropriate option mordeczko");
            }
        }
    }

    public void showMenu() {
        System.out.println();
        System.out.print("""
                1. show products
                2. add to cart
                3. show cart
                4. place order
                5. exit
                """);
    }

    public void showProducts() {
        displayService.showProducts(productManager.getProducts());
    }

    public void addToCart() {
        displayService.ask("enter product id: ");
        String id = scanner.nextLine();
        try {
            Product product = productManager.findProduct(id);

            displayService.ask("enter quantity: ");
            long quantity = scanner.nextLong();
            if (quantity <= 0) {
                throw new InvalidQuantityException("quantity must be more than 0");
            }
            scanner.nextLine();

            List<Configuration> configs = new ArrayList<>();
            CartItem item = new CartItem(product, quantity, configs);
            cart.addItem(item);
            displayService.showMessage("added to cart");

        } catch (ProductNotFoundException | InvalidQuantityException e) {
            displayService.showMessage(e.getMessage());
        }
    }

    public void showCart() {
        displayService.showCart(cart.getItems());
    }

    public void placeOrder() {
        try {
            Order order = cart.placeOrder(orderProcessor);
            orderRepository.saveOrder(order);
            displayService.showOrder(order);
            displayService.showMessage("order placed");
        } catch (EmptyCartException e) {
            displayService.showMessage(e.getMessage());
        }
    }
}