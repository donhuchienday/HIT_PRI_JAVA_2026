package model;

import java.util.List;

public interface ProductService {
    void addProduct(Product product);
    Product findById(String id);
    List<Product> getAllProducts();
}