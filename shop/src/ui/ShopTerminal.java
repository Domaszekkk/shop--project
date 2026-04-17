package ui;

import exception.EmptyCartException;
import exception.InvalidQuantityException;
import exception.ProductNotFoundException;
import model.*;
import repository.OrderRepository;
import service.DisplayService;
import service.OrderProcessor;
import service.ProductManager;
import service.DefaultPromotionService;

import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;
// główna klasa do interakcji z uzytkownikiem
// tutaj uzytkownik wybiera opcje dodaje do koszyka i składa zamówienie
public class ShopTerminal {
    private final ProductManager productManager;
    private final Cart cart;
    private final OrderProcessor orderProcessor;
    private final Scanner scanner;
    private final DisplayService displayService;
    private final OrderRepository orderRepository;
    private final DefaultPromotionService defaultPromotionService;
    public ShopTerminal(ProductManager productManager,
                        Cart cart,
                        OrderProcessor orderProcessor,
                        DisplayService displayService,
                        Scanner scanner,
                        OrderRepository orderRepository,
                        DefaultPromotionService defaultPromotionService) {

        this.productManager = productManager;
        this.cart = cart;
        this.orderProcessor = orderProcessor;
        this.displayService = displayService;
        this.scanner = scanner;
        this.orderRepository = orderRepository;
        this.defaultPromotionService = defaultPromotionService;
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
        displayService.showProducts(productManager.getProducts());
        displayService.ask("enter product id: ");
        String id = scanner.nextLine();
        try {
            Product product = productManager.findProduct(id)
                    .orElseThrow(() -> new ProductNotFoundException("product not found"));
            List<Configuration> configs = chooseConfigurations(product);
            long quantity = readQuantity();
            CartItem item = new CartItem(product, quantity, configs);
            cart.addItem(item);
            displayService.showMessage("added to cart");
        } catch (ProductNotFoundException | InvalidQuantityException e) {
            displayService.showMessage(e.getMessage());
        }
    }
    // pozwala uzytkownikowi wybrać konfiguracje produktu
    // dla większości kategorii wybór pojedynczy,
    // dla akcesoriów możliwy wybór wielu opcji
    private List<Configuration> chooseConfigurations(Product product) {
        Map<ConfigurationType, List<Configuration>> configsMap =
                product.getAvailableConfigurations();
        List<Configuration> chosen = new ArrayList<>();
        if (configsMap.isEmpty()) {
            displayService.showMessage("No configurations available");
            return chosen;
        }
        for (ConfigurationType category : configsMap.keySet()) {
            handleCategory(category, configsMap.get(category), chosen);
        }
        return chosen;
    }

    private void handleMultipleChoice(List<Configuration> options, List<Configuration> chosen) {
        displayService.ask("choose accessories (np. 1 2): ");
        String[] choices = scanner.nextLine().split(" ");
        for (String c : choices) {
            int idx = Integer.parseInt(c);
            if (idx > 0 && idx <= options.size()) {
                chosen.add(options.get(idx - 1));
            }
        }
    }

    private void handleSingleChoice(List<Configuration> options, List<Configuration> chosen) {
        int choice = readChoice();
        if (choice > 0 && choice <= options.size()) {
            chosen.add(options.get(choice - 1));
        }
    }

    private void handleCategory(ConfigurationType category, List<Configuration> options,
                                List<Configuration> chosen) {
        displayService.showMessage("Choose " + category.getName());
        displayService.showConfigurations(options);
        if (category == ConfigurationType.ACCESSORIES) {
            handleMultipleChoice(options, chosen);
        } else {
            handleSingleChoice(options, chosen);
        }
    }

    private int readChoice() {
        displayService.ask("choose option : ");
        return Integer.parseInt(scanner.nextLine());
    }

    private long readQuantity() throws InvalidQuantityException {
        displayService.ask("enter quantity: ");
        long quantity = Long.parseLong(scanner.nextLine());
        if (quantity <= 0) {
            throw new InvalidQuantityException("quantity must be more than 0");
        }
        return quantity;
    }

    public void showCart() {
        displayService.showCart(cart.getItems());
    }
    // proces składania zamówienia:
    // 1.tworzymy order z koszyka
    // 2.pobieramy kod promocyjny
    // 3.liczymy finalną cenę
    // 4.zapisujemy zamówienie do pliku
    public void placeOrder() {
        try {
            Order order = cart.placeOrder(orderProcessor);
            String code = askForPromoCode();
            BigDecimal finalPrice = applyPromotion(code, order.getTotalPrice());
            displayService.showOrder(order);
            displayService.showMessage("final price: " + finalPrice);
            displayService.showMessage("order placed");
            orderRepository.saveOrder(order, finalPrice);
        } catch (EmptyCartException e) {
            displayService.showMessage(e.getMessage());
        }
    }

    private String askForPromoCode() {
        displayService.ask("enter promo code (or press enter): ");
        return scanner.nextLine();
    }

    private BigDecimal applyPromotion(String code, BigDecimal total) {
        if (code.isBlank()) {
            return total;
        }
        BigDecimal newTotal = defaultPromotionService.applyDiscount(code, total);
        if (newTotal.compareTo(total) < 0) {
            displayService.showMessage("discount applied!");
            return newTotal;
        }
        displayService.showMessage("invalid promo code");
        return total;
    }
}