package repository;

import model.CartItem;
import model.Configuration;
import model.Order;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
// odpowiada za zapis zamówień do pliku
// używamy synchronized żeby kilka wątków nie zapisywało naraz (bezpieczny zapis)
public class OrderRepository {
    private static final String FILE_NAME = "orders.txt";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")
            .withZone(ZoneId.systemDefault());

    private File ensureFileExists() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            file.createNewFile();
        }
        return file;
    }

    private String generateOrderId() {
        return "ORD-" + UUID.randomUUID().toString().substring(0, 8);
    }

    private void writeConfigurations(BufferedWriter writer, CartItem item) throws IOException {
        writer.write("CONFIG:");
        writer.newLine();
        for (Configuration config : item.chosenConfigurations()) {
            writer.write("- " + config.type() + ": " + config.name());
            writer.newLine();
        }
    }

    private void writeItems(BufferedWriter writer, Order order) throws IOException {
        for (CartItem item : order.getItems()) {
            writer.write("ITEM:");
            writer.newLine();
            writer.write("PRODUCT: " + item.product().getName());
            writer.newLine();
            writer.write("QUANTITY: " + item.quantity());
            writer.newLine();
            writeConfigurations(writer, item);
            writer.newLine();
        }
    }
    // zapisuje zamówienie do pliku w czytelnym formacie
    // generuje unikalne ID i zapisuje finalną cenę (po rabacie)
    public synchronized void saveOrder(Order order, BigDecimal finalPrice) {
        try {
            File file = ensureFileExists();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
                String orderId = generateOrderId();
                writer.write("ORDER: " + orderId + " | TIME: " +
                        FORMATTER.format(order.getOrderTime()) + " | TOTAL: " + finalPrice);
                writer.newLine();
                writer.newLine();
                writeItems(writer, order);
                writer.write("----");
                writer.newLine();
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}