package config;

import model.*;
import repository.OrderRepository;
import service.*;
import ui.ShopTerminal;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class AppConfig {

    public static ShopTerminal createTerminal() {
        ProductManager productManager = new ProductManager();
        addTestData(productManager);

        TimeService timeService = new TimeService();
        OrderProcessor orderProcessor = new OrderProcessor(timeService);
        DisplayService displayService = new DisplayService();
        Scanner scanner = new Scanner(System.in);
        OrderRepository orderRepository = new OrderRepository();
        DefaultPromotionService defaultPromotionService = new DefaultPromotionService();
        Cart cart = new Cart();

        return new ShopTerminal(
                productManager,
                cart,
                orderProcessor,
                displayService,
                scanner,
                orderRepository,
                defaultPromotionService
        );
    }

    private static void addTestData(ProductManager productManager) {
        if (!productManager.getProducts().isEmpty()) {
            return;
        }

        Map<ConfigurationType, List<Configuration>> laptopConfig = new HashMap<>();
        laptopConfig.put(ConfigurationType.RAM, List.of(
                new Configuration(ConfigurationType.RAM, "8gb", new BigDecimal("0")),
                new Configuration(ConfigurationType.RAM, "16gb", new BigDecimal("300"))
        ));

        laptopConfig.put(ConfigurationType.PROCESSOR, List.of(
                new Configuration(ConfigurationType.PROCESSOR, "i5", new BigDecimal("0")),
                new Configuration(ConfigurationType.PROCESSOR, "i7", new BigDecimal("800"))
        ));

        laptopConfig.put(ConfigurationType.SCREEN_SIZE, List.of(
                new Configuration(ConfigurationType.SCREEN_SIZE, "13 inch", new BigDecimal("0")),
                new Configuration(ConfigurationType.SCREEN_SIZE, "15 inch", new BigDecimal("400")),
                new Configuration(ConfigurationType.SCREEN_SIZE, "17 inch", new BigDecimal("800"))
        ));

        Map<ConfigurationType, List<Configuration>> computerConfig = new HashMap<>();
        computerConfig.put(ConfigurationType.RAM, List.of(
                new Configuration(ConfigurationType.RAM, "16gb", new BigDecimal("0")),
                new Configuration(ConfigurationType.RAM, "32gb", new BigDecimal("600"))
        ));

        computerConfig.put(ConfigurationType.PROCESSOR, List.of(
                new Configuration(ConfigurationType.PROCESSOR, "i7", new BigDecimal("0")),
                new Configuration(ConfigurationType.PROCESSOR, "i9", new BigDecimal("1200"))
        ));

        Map<ConfigurationType, List<Configuration>> phoneConfig = new HashMap<>();
        phoneConfig.put(ConfigurationType.COLOR, List.of(
                new Configuration(ConfigurationType.COLOR, "black", new BigDecimal("0")),
                new Configuration(ConfigurationType.COLOR, "gold", new BigDecimal("400"))
        ));

        phoneConfig.put(ConfigurationType.ACCESSORIES, List.of(
                new Configuration(ConfigurationType.ACCESSORIES, "case", new BigDecimal("100")),
                new Configuration(ConfigurationType.ACCESSORIES, "headphones", new BigDecimal("300"))
        ));

        Product laptop = new Product(
                "1",
                "laptop",
                ProductType.COMPUTER,
                new BigDecimal("3000"),
                laptopConfig,
                10
        );

        Product computer = new Product(
                "2",
                "computer",
                ProductType.COMPUTER,
                new BigDecimal("4000"),
                computerConfig,
                10
        );

        Product phone = new Product(
                "3",
                "phone",
                ProductType.SMARTPHONE,
                new BigDecimal("2000"),
                phoneConfig,
                20
        );

        Product cable = new Product(
                "4",
                "HDMI cable",
                ProductType.ELECTRONICS,
                new BigDecimal("50"),
                new HashMap<>(),
                100
        );

        productManager.addProduct(laptop);
        productManager.addProduct(computer);
        productManager.addProduct(phone);
        productManager.addProduct(cable);
    }
}