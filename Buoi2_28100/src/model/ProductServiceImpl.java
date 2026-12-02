package model;

import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements ProductService {
    private final List<Product> products = new ArrayList<>();

    @Override
    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Sản phẩm không được rỗng.");
        }
        if (product.getPrice() <= 0) {
            throw new IllegalArgumentException("Giá sản phẩm phải lớn hơn 0.");
        }
        if (product.getStock() < 0) {
            throw new IllegalArgumentException("Tồn kho không được âm.");
        }
        products.add(product);
    }

    @Override
    public Product findById(String id) {
        for (Product p : products) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        throw new IllegalArgumentException("Không tìm thấy sản phẩm.");
    }

    @Override
    public List<Product> getAllProducts() {
        return products;
    }
}