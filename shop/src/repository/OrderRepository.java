package repository;

import model.Order;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class OrderRepository {
    private static final String FILE_NAME = "orders.txt";

    public synchronized void saveOrder(Order order) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(order.getOrderId() + "," +
                    order.getTotalPrice() + "," +
                    order.getOrderTime());
            writer.newLine();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}