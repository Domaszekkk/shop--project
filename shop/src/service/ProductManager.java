package service;

import model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
// zarządza produktami w pamięci (bez bazy danych)
// odpowiada za dodawanie i wyszukiwanie produktów
public class ProductManager {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(String id) {
        products.removeIf(p -> p.getId().equals(id));
    }

    public Optional<Product> findProduct(String id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public List<Product> getProducts() {
        return products;
    }
}