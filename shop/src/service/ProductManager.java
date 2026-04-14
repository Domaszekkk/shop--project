package service;

import exception.ProductNotFoundException;
import model.Product;
import repository.ProductRepository;

import java.util.List;
import java.util.ArrayList;

public class ProductManager {
    private final ProductRepository productRepository;
    List<Product> products;

    public ProductManager(ProductRepository productRepository) {
        this.productRepository = productRepository;
        this.products = productRepository.loadProducts();
    }

    void addProduct(Product product) {
        products.add(product);
    }

    void removeProduct(String id) {
        products.removeIf(p -> p.getId().equals(id));
    }

    public Product findProduct(String id) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        throw new ProductNotFoundException("product with id " + id + " not found");
    }

    public List<Product> getProducts() {
        return products;
    }
}