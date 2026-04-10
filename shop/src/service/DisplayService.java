package service;

import model.Product;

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
}